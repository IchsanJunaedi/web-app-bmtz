package com.bmtz.service;

import com.bmtz.dao.SystemDao;
import com.bmtz.model.AppStatus;
import org.springframework.stereotype.Service;

/**
 * Service layer coordinating application health and metadata.
 */
@Service
public class SystemService {

    private final SystemDao systemDao;

    public SystemService(SystemDao systemDao) {
        this.systemDao = systemDao;
    }

    /**
     * Builds the current application and PostgreSQL status.
     *
     * @return populated AppStatus
     */
    public AppStatus getAppStatus() {
        try {
            String version = systemDao.fetchDatabaseVersion();
            return new AppStatus("BMTZ Web App", "UP", true, version);
        } catch (Exception ex) {
            return new AppStatus("BMTZ Web App", "UP (DB Disconnected)", false, "Unavailable");
        }
    }
}
