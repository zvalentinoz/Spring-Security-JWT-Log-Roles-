package com.valentino.SpringSecurityJWT.service;

import com.valentino.SpringSecurityJWT.dto.ReqRes;
import com.valentino.SpringSecurityJWT.entity.OurUsers;
import com.valentino.SpringSecurityJWT.repository.OurUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class AuthService {

    //4 dependencies que usaremos para la autenticacion y autorizacion
    @Autowired
    private OurUserRepo ourUserRepo;
    @Autowired
    private  JWTUtils jwtUtils;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;

    public ReqRes signUp(ReqRes registrationRequest){
        //guardar el usuario en la base de datos
        ReqRes resp = new ReqRes();
        try{
            OurUsers ourUsers = new OurUsers();
            ourUsers.setEmail(registrationRequest.getEmail());
            ourUsers.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
            ourUsers.setRole(registrationRequest.getRole());
            OurUsers ourUserResult = ourUserRepo.save(ourUsers);
            if(ourUserResult != null && ourUserResult.getId()>0){
                resp.setOurUsers(ourUserResult);
                resp.setMessage("User Saved Suceessfully");
                resp.setStatusCode(200);
            }
        }catch (Exception e){
        resp.setStatusCode(500);
        resp.setError(e.getMessage());
        }
        return resp;
    }

    public  ReqRes singIn(ReqRes signinRequest){
        ReqRes response = new ReqRes();
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    signinRequest.getEmail(),signinRequest.getPassword()
            ));
            var user = ourUserRepo.findByEmail(signinRequest.getEmail()).orElseThrow();
            System.out.println("User es: " + user);
            var jwt = jwtUtils.generateToken(user);
            var refreshToken = jwtUtils.generateRefreshToken(new HashMap<>(),user);
            response.setStatusCode(200);
            response.setToken(jwt);
            response.setRefreshToken(refreshToken);
            response.setExpirationTime("24Hr");
            response.setMessage("Successfully Signed In");

            // manejo de excepciones
        }catch (Exception e){
            response.setStatusCode(500);
            response.setError(e.getMessage());
        }
        return   response;
    }

    public ReqRes refreshToken(ReqRes refreshTokenReqiest){
        ReqRes response = new ReqRes();
        String ourEmail = jwtUtils.extractUsername(refreshTokenReqiest.getRefreshToken());
        OurUsers users = ourUserRepo.findByEmail(ourEmail).orElseThrow();
        if(jwtUtils.isTokenValid(refreshTokenReqiest.getToken(),users)){
             var jwt = jwtUtils.generateToken(users);
            response.setStatusCode(200);
            response.setToken(jwt);
            response.setRefreshToken(refreshTokenReqiest.getRefreshToken());
            response.setExpirationTime("24Hr");
            response.setMessage("Successfully Refreshed Token ");
        }
        response.setStatusCode(500);
        return  response;
    }


}
