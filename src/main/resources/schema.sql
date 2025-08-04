CREATE OR REPLACE FUNCTION find_non_expired_token_by_token(varchar)
RETURNS TABLE (expirable_token_id INT, creation_timestamp TIMESTAMP, token varchar)
AS '
BEGIN
    RETURN QUERY
    SELECT e.expirable_token_id, e.creation_timestamp, e.token
    FROM expirable_tokens e
    WHERE e.token = $1 and now() - e.creation_timestamp <= interval ''5 minutes'';
END;
' LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE delete_expired_tokens()
LANGUAGE plpgsql
AS '
BEGIN
    delete from expirable_tokens e where now() - e.creation_timestamp > interval ''5 minutes'';
END';
