package com.deepsurvey.repository;

import com.deepsurvey.model.Setting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettingRepository extends JpaRepository<Setting, String> { }
