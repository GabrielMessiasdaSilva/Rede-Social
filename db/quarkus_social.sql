CREATE TABLE USERS (
                       id INT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(100),
                       age INT NOT NULL,
                       PRIMARY KEY (id)
);

CREATE TABLE POST (
                      id INT NOT NULL PRIMARY KEY,
                      post_text VARCHAR(150) NOT NULL,
                      datetime TIMESTAMP,
                      user_id INT NOT NULL,
                      CONSTRAINT fk_post_user
                          FOREIGN KEY (user_id)
                              REFERENCES USERS(id)
);