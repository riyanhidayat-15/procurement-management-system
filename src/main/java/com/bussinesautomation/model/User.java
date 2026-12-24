package com.bussinesautomation.model;

import java.time.LocalDateTime;

public class User {
    private String id;
    private String email;
    private String passwordHash;
    private String name;
    private boolean isActive;
    private int failedLogin;
    private LocalDateTime lockedUntil;
    private LocalDateTime createdAt;
}
