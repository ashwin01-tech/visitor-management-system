package com.vms.ui;

import com.vms.model.User;
import com.vms.service.AuthenticationService;

/**
 * ReceptionistDashboard - Specialized dashboard window for Receptionist users.
 */
public class ReceptionistDashboard extends MainDashboardFrame {

    public ReceptionistDashboard(User user, AuthenticationService authService) {
        super(user, authService);
    }
}
