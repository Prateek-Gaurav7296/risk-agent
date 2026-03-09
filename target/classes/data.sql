-- Initial configurations for Rules
INSERT INTO rule_configuration (rule_id, rule_name, risk_weight, enabled) VALUES ('AUTOMATION_WEBDRIVER', 'WebDriver Automation Detected', 80, true);
INSERT INTO rule_configuration (rule_id, rule_name, risk_weight, enabled) VALUES ('HEADLESS_BROWSER', 'Headless Browser Detected', 60, true);

-- Initial global risk configurations
-- NEW_DEVICE_SCORE
INSERT INTO risk_configuration (config_key, config_value) VALUES ('NEW_DEVICE_SCORE', 20);
-- THRESHOLD_BLOCK
INSERT INTO risk_configuration (config_key, config_value) VALUES ('THRESHOLD_BLOCK', 100);
-- THRESHOLD_STEP_UP
INSERT INTO risk_configuration (config_key, config_value) VALUES ('THRESHOLD_STEP_UP', 70);
