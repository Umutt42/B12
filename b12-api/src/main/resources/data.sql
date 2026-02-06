/*INSERT INTO license_type (code, label, description, archived, created_at, updated_at)
VALUES
    ('NP', 'NP', 'Distribution / Conseil - Produits non professionnels', false, now(), now()),
    ('P1', 'P1', 'Assistant usage professionnel', false, now(), now()),
    ('P2', 'P2', 'Usage professionnel', false, now(), now()),
    ('P3', 'P3', 'Distribution - Conseil', false, now(), now()),
    ('PS', 'PS', 'Usage professionnel spécifique', false, now(), now());
*/
INSERT INTO theme (label, description, archived, created_at, updated_at)
VALUES
    ('Communication', 'Communication autour de l’utilisation des PPP', false, now(), now()),
    ('Législation', 'Cadre légal lié aux produits phytopharmaceutiques', false, now(), now());

INSERT INTO sub_theme (theme_id, label, description, archived, created_at, updated_at)
VALUES
    (1, 'Communication sur les lieux de vente',
     'Communication sur les lieux de vente de PPP à usage pro ou non-pro',
     false, now(), now()),

    (1, 'Conseils de communication proactive',
     'Conseils de communication envers les publics exposés (passants, riverains, collègues)',
     false, now(), now()),

    (1, 'Échanges entre titulaires',
     'Échanges (consignes, règles, informations) entre titulaires P1, P2 et P3',
     false, now(), now());

INSERT INTO sub_theme (theme_id, label, description, archived, created_at, updated_at)
VALUES
    (2, 'Utilisation et stockage des PPP',
     'Règles d’utilisation et de stockage des produits phytopharmaceutiques',
     false, now(), now()),

    (2, 'Gestion des emballages et effluents',
     'Gestion des emballages, effluents phytosanitaires et déchets',
     false, now(), now()),

    (2, 'Espaces publics et groupes vulnérables',
     'Protection des espaces publics et groupes vulnérables',
     false, now(), now()),

    (2, 'Impacts du non-respect de la législation',
     'Produits non autorisés, résidus, conditionnalité, résistances',
     false, now(), now());
