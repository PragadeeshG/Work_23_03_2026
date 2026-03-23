create table if not exists rebuilt_ssl_indicators(
ssl_extension varchar(255) not null,
first_bundle varchar(255) null,
ssl_script varchar(255) null,
node_indicator varchar(255) null,
browser_indicator varchar(255) null,
simultaneous_platforms varchar(255) null,
down_stream_name varchar(255) null,
counts Integer null,
tracking_id varchar(255) null,
service_version varchar(255) null,
entity_state varchar(255) null,
constraint rebuilt_ssl_indicators_pk primary key(ssl_extension));