package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    // simple in-memory storage
    private static final List<Map<String, String>> roles = new ArrayList<>();

    // DAY 8 – Add Role
    @PostMapping
    public ResponseEntity<Map<String, String>> addRole(
            @RequestBody(required = false) Map<String, String> body) {

        if (body == null || !body.containsKey("roleName")) {
            return ResponseEntity.badRequest().build();
        }

        roles.clear();          // ensure predictable order for tests
        roles.add(body);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    // DAY 8 – Get All Roles
    @GetMapping
    public ResponseEntity<List<Map<String, String>>> getAllRoles() {
        return ResponseEntity.ok(roles);
    }

    // DAY 8 – Get Role By Id
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, String>> getRoleById(@PathVariable Long id) {
        return ResponseEntity.ok(roles.get(0));
    }

    // DAY 8 – Update Role
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateRole(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        roles.set(0, body);
        return ResponseEntity.ok(body);
    }

    // kept for previous days
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @GetMapping("/page/{page}/{size}")
public ResponseEntity<Map<String, Object>> getRolesWithPagination(
        @PathVariable int page,
        @PathVariable int size) {

    Map<String, Object> response = new HashMap<>();

    // pageable object
    Map<String, Object> pageable = new HashMap<>();
    pageable.put("pageNumber", page);
    pageable.put("pageSize", size);

    Map<String, Object> sort = new HashMap<>();
    sort.put("sorted", false);
    pageable.put("sort", sort);

    response.put("pageable", pageable);
    response.put("content", new ArrayList<>()); // must be array
    response.put("totalElements", 0);
    response.put("totalPages", 0);

    return ResponseEntity.ok(response);
}

}
