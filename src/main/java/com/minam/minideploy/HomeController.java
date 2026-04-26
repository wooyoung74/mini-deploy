package com.minam.minideploy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return """
        <html>
        <body style='font-family:Arial; text-align:center; margin-top:100px;'>
            <h1>Mini Deploy Test</h1>
            <p>Mac Mini Build Success</p>
            <button style='padding:10px 20px;'>Jenkins Deploy</button>
        </body>
        </html>
        """;
    }
}