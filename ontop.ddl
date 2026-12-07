--
-- PostgreSQL database dump
--

\restrict xKqE5ghdfVCfQEQsCHfHuwvbDhjgUaiVYpdjBcpc4sPctADasklfaD2cl09Mrnr

-- Dumped from database version 18.6 (Ubuntu 18.6-0ubuntu0.26.04.1)
-- Dumped by pg_dump version 18.6 (Ubuntu 18.6-0ubuntu0.26.04.1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: sammeln; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.sammeln (
    zeit timestamp without time zone NOT NULL,
    cpu double precision NOT NULL,
    mem double precision NOT NULL,
    benutzer character(8) NOT NULL,
    befehl character varying(255) NOT NULL
);


ALTER TABLE public.sammeln OWNER TO postgres;

--
-- Name: smmeln; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.smmeln (
    zeit timestamp without time zone NOT NULL,
    cpu double precision NOT NULL,
    mem double precision NOT NULL,
    benutzer character(8) NOT NULL,
    befehl character varying(255) NOT NULL
);


ALTER TABLE public.smmeln OWNER TO postgres;

--
-- Name: tageswerte; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tageswerte (
    zeit date NOT NULL,
    anzahl integer NOT NULL,
    cpu double precision NOT NULL,
    benutzer character(8) NOT NULL,
    befehl character varying(255) NOT NULL
);


ALTER TABLE public.tageswerte OWNER TO postgres;

--
-- Name: i01; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX i01 ON public.sammeln USING btree (date(zeit));


--
-- Name: TABLE sammeln; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.sammeln TO ontop;


--
-- Name: TABLE tageswerte; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.tageswerte TO ontop;


--
-- PostgreSQL database dump complete
--

\unrestrict xKqE5ghdfVCfQEQsCHfHuwvbDhjgUaiVYpdjBcpc4sPctADasklfaD2cl09Mrnr

