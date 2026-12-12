package org.example.accessbasededonnees.Security;
import org.example.accessbasededonnees.model.Profiles;
import org.example.accessbasededonnees.repository.AppUserProfileRepository;
import org.example.accessbasededonnees.security.JwtProvider;
import org.example.accessbasededonnees.security.JwtValidation;
import org.example.accessbasededonnees.util.ExtractToken;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class TokenTest {
    @Autowired
    private  JwtProvider jwtProvider;
    @Autowired
    private  AppUserProfileRepository appUserProfileRepository;

    @Autowired
    private JwtValidation jwtValidation;

    @Test
    public void isValidToken(){
        String userEmail =  "test@mail.com";
        String badToken = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=";
        Optional<Profiles> profile = appUserProfileRepository.findProfilesByEmail(userEmail) ;
        List<Profiles> userProfile = new ArrayList<>();
        profile.ifPresent(userProfile::add);
        String token = jwtProvider.createAccessToken(userEmail, userProfile,"access_token");
        jwtValidation.isValidToken(token);
    }



}
