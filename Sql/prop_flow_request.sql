create table if not exists prop_flow_request(
request_id bigint not null,
flow_id bigint null,
requested_by varchar(255) null,
requested_string varchar(255) null,
request_type varchar(255) null,
approval_status varchar(255) null,
approved_by varchar(255) null,
approved_string varchar(255) null,
remarks varchar(255) null,
constraint prop_flow_request_pk primary key(request_id));