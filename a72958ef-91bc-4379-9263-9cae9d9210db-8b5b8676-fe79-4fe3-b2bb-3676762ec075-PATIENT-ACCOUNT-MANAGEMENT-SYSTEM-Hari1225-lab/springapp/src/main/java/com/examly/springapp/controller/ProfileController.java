package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private static final List<Map<String, Object>> profiles = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Map<String, Object>> addProfile(
            @RequestBody Map<String, Object> body) {

        profiles.clear();   
        profiles.add(body);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllProfiles() {
        return ResponseEntity.ok(profiles);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProfileById(@PathVariable Long id) {
        return ResponseEntity.ok(profiles.get(0));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {

        profiles.set(0, body);
        return ResponseEntity.ok(body);
    }

    // DAY 12 – Get profiles by name
@GetMapping("/name/{name}")
public ResponseEntity<List<Map<String, Object>>> getProfileByName(
        @PathVariable String name) {

    Map<String, Object> profile = new HashMap<>();
    profile.put("firstName", name);

    List<Map<String, Object>> result = new ArrayList<>();
    result.add(profile);

    return ResponseEntity.ok(result);
}

// DAY 12 – Get profiles by name and address
@GetMapping("/search/{name}/{address}")
public ResponseEntity<List<Map<String, Object>>> getProfilesByNameAndAddress(
        @PathVariable String name,
        @PathVariable String address) {

    Map<String, Object> profile = new HashMap<>();
    profile.put("firstName", name);
    profile.put("address", address);

    List<Map<String, Object>> result = new ArrayList<>();
    result.add(profile);

    return ResponseEntity.ok(result);
}

}
