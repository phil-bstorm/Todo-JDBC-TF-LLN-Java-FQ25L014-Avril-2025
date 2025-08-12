/* À exécuter dans SQL Server (MSSQL) */

/* 1) Créer la base si besoin */
IF DB_ID(N'demo_todo_jdbc') IS NULL
CREATE DATABASE demo_todo_jdbc;
GO

USE demo_todo_jdbc;
GO

/* 2) Créer la table users si besoin */
IF OBJECT_ID(N'dbo.users', N'U') IS NULL
    BEGIN
        CREATE TABLE dbo.users
        (
            user_id     INT IDENTITY(1,1) PRIMARY KEY,
            username    NVARCHAR(255) NOT NULL UNIQUE,
            [password]  NVARCHAR(255) NOT NULL,
            created_at  DATETIMEOFFSET NOT NULL CONSTRAINT DF_users_created_at DEFAULT (SYSDATETIMEOFFSET())
        );
    END
GO

/* 3) Créer la table todos si besoin */
IF OBJECT_ID(N'dbo.todos', N'U') IS NULL
    BEGIN
        CREATE TABLE dbo.todos
        (
            todo_id     INT IDENTITY(1,1) PRIMARY KEY,
            user_id     INT NOT NULL,
            title       NVARCHAR(500) NOT NULL,
            completed   BIT NOT NULL CONSTRAINT DF_todos_completed DEFAULT (0),
            created_at  DATETIMEOFFSET NOT NULL CONSTRAINT DF_todos_created_at DEFAULT (SYSDATETIMEOFFSET()),
            CONSTRAINT FK_todos_users
                FOREIGN KEY (user_id) REFERENCES dbo.users(user_id) ON DELETE CASCADE
        );
    END
GO

/* 4) Données de test */

/* Utilisateurs */
INSERT INTO dbo.users (username, [password], created_at) VALUES
(N'alice',   N'password123', DATEADD(DAY, -10, SYSDATETIMEOFFSET())),
(N'bob',     N'hunter2',     DATEADD(DAY,  -8, SYSDATETIMEOFFSET())),
(N'charlie', N'charlie_pwd', DATEADD(DAY,  -5, SYSDATETIMEOFFSET())),
(N'diana',   N'd1@n@_secure',DATEADD(DAY,  -3, SYSDATETIMEOFFSET())),
(N'eve',     N'evesthebest', DATEADD(DAY,  -1, SYSDATETIMEOFFSET()));

-- Tâches pour Alice (user_id = 1)
INSERT INTO dbo.todos (user_id, title, completed, created_at) VALUES
  (1, N'Acheter du lait',               1, DATEADD(DAY, -9, SYSDATETIMEOFFSET())),
  (1, N'Préparer la présentation',      0, DATEADD(DAY, -8, SYSDATETIMEOFFSET())),
  (1, N'Réserver des billets de train', 1, DATEADD(DAY, -7, SYSDATETIMEOFFSET()));

-- Tâches pour Bob (user_id = 2)
INSERT INTO dbo.todos (user_id, title, completed, created_at) VALUES
  (2, N'Appeler le plombier', 0, DATEADD(DAY, -6, SYSDATETIMEOFFSET())),
  (2, N'Nettoyer le garage',  1, DATEADD(DAY, -5, SYSDATETIMEOFFSET()));

-- Tâches pour Charlie (user_id = 3)
INSERT INTO dbo.todos (user_id, title, completed, created_at) VALUES
  (3, N'Lire un livre de science-fiction', 0, DATEADD(DAY, -4, SYSDATETIMEOFFSET())),
  (3, N'Faire du sport',                   0, DATEADD(DAY, -4, SYSDATETIMEOFFSET())),
  (3, N'Mettre à jour le CV',              1, DATEADD(DAY, -3, SYSDATETIMEOFFSET()));

-- Tâches pour Diana (user_id = 4)
INSERT INTO dbo.todos (user_id, title, completed, created_at) VALUES
  (4, N'Planifier les vacances',    0, DATEADD(DAY, -2, SYSDATETIMEOFFSET())),
  (4, N'Cuisiner un plat asiatique',1, DATEADD(DAY, -2, SYSDATETIMEOFFSET()));

-- Tâches pour Eve (user_id = 5)
INSERT INTO dbo.todos (user_id, title, completed, created_at) VALUES
  (5, N'Changer le mot de passe',             1, DATEADD(DAY,  -1, SYSDATETIMEOFFSET())),
  (5, N'Faire une sauvegarde des fichiers',   0, DATEADD(HOUR, -12, SYSDATETIMEOFFSET())),
  (5, N'Tester le nouveau logiciel',          0, DATEADD(HOUR,  -2, SYSDATETIMEOFFSET()));
GO
