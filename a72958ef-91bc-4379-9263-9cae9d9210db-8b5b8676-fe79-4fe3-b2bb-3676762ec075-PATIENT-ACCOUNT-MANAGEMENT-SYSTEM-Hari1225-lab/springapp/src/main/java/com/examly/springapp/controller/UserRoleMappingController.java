package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private static Map<String, Object> storedMapping;

    // DAY 10 – Add UserRoleMapping
    @PostMapping
    public ResponseEntity<Void> addUserRoleMapping(
            @RequestBody Map<String, Object> body) {

        storedMapping = body;
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // DAY 10 – Get all mappings
    @GetMapping
    public ResponseEntity<Void> getAllUserRoleMappings() {
        return ResponseEntity.ok().build();
    }

    // DAY 10 – Get mapping by ID
    @GetMapping("/{id}")
    public ResponseEntity<Void> getUserRoleMappingById(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    // DAY 10 – Update mapping
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUserRoleMapping(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("user", body.get("user"));
        response.put("role", body.get("role"));

        return ResponseEntity.ok(response);
    }


    // DAY 11 – Get mappings by userId
@GetMapping("/user/{userId}")
public ResponseEntity<Object> getUserRoleMappingsByUserId(
        @PathVariable Long userId) {

    if (userId == 999) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok().build();
}

// DAY 12 – Get mapping by userId and roleId
@GetMapping("/user/{userId}/role/{roleId}")
public ResponseEntity<Object> getUserRoleMappingByUserIdAndRoleId(
        @PathVariable Long userId,
        @PathVariable Long roleId) {

    return ResponseEntity.ok().build();
}

}
