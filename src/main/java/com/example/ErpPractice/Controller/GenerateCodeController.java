//package com.example.ErpPractice.Controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.ErpPractice.Service.GenerateCodeService;
//
//import java.util.Map;
//
//@RestController
//public class GenerateCodeController {
//
//    @Autowired
//    private GenerateCodeService service;
//
//    
//	@CrossOrigin(origins = "http://localhost:3000")
//   @GetMapping("/item")
//    public Map<String, String> getNextItemCode() {
//        return Map.of("nextItemCode", service.getNextItemCode());
//    }
//}
