CREATE TABLE IF NOT EXISTS EXERCISE(
    id INT NOT NULL,
    startedon timestamp NOT NULL,
    completedon timestamp NOT NULL,
    setsforchest INT,
    setsforback INT,
    setsforshoulders INT,
    setsforbiceps INT,
    setsfortriceps INT,
    setsforquads INT,
    setsforhams INT,
    location varchar(15) NOT NULL,
    version Int,
    PRIMARY KEY (id)
);