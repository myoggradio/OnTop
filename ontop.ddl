--
-- PostgreSQL database dump
--

\restrict U7e2vtYvLrcsGru0bzi1K6Di63QgNxtJvqsk7pK06nZSVFtUPX4oj1Q2kn3XtGM

-- Dumped from database version 18.7 (Ubuntu 18.7-0ubuntu0.26.04.1)
-- Dumped by pg_dump version 18.7 (Ubuntu 18.7-0ubuntu0.26.04.1)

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
-- Name: cpuraw; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cpuraw (
    zeit timestamp with time zone NOT NULL,
    cpu double precision NOT NULL
);


ALTER TABLE public.cpuraw OWNER TO postgres;

--
-- Name: sammeln; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.sammeln (
    zeit timestamp with time zone NOT NULL,
    cpu double precision NOT NULL,
    mem double precision NOT NULL,
    benutzer character(8) NOT NULL,
    befehl character varying(255) NOT NULL
);


ALTER TABLE public.sammeln OWNER TO postgres;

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
-- Name: tomcatraw; Type: TABLE; Schema: public; Owner: postgres






































--

CREATE TABLE public.tomcatraw (
    datum character(20) NOT NULL,
    dauer integer NOT NULL,
    pfad character varying(255) NOT NULL,
    ip character varying(255),
    status integer,
    cpu integer DEFAULT 0
);


ALTER TABLE public.tomcatraw OWNER TO postgres;

--
-- Name: i01; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX i01 ON public.sammeln USING btree (date(timezone('Europe/Berlin'::text, zeit)));


--
-- Name: i02; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX i02 ON public.tomcatraw USING btree ("substring"((datum)::text, 0, 11));


--
-- Name: i03; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX i03 ON public.cpuraw USING btree (date(timezone('Europe/Berlin'::text, zeit)));


--
-- Name: TABLE cpuraw; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.cpuraw TO ontop;


--
-- Name: TABLE sammeln; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.sammeln TO ontop;


--
-- Name: TABLE tageswerte; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.tageswerte TO ontop;


--
-- Name: TABLE tomcatraw; Type: ACL; Schema: public; Owner: postgres
--

GRANT ALL ON TABLE public.tomcatraw TO ontop;


--
-- PostgreSQL database dump complete
--

\unrestrict U7e2vtYvLrcsGru0bzi1K6Di63QgNxtJvqsk7pK06nZSVFtUPX4oj1Q2kn3XtGM

