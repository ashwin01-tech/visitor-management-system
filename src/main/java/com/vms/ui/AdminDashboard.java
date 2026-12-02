package com.vms.ui;

import com.vms.model.User;
import com.vms.service.AuthenticationService;

/**
 * AdminDashboard - Specialized dashboard window for Administrator users.
 */
public class AdminDashboard extends MainDashboardFrame {

    public AdminDashboard(User user, AuthenticationService authService) {
        super(user, authService);
    }
}
