create table if not exists prop_flow_request_details(
request_detail_id bigint not null,
request_id bigint null,
field_name varchar(255) null,
old_value varchar(255) null,
new_value varchar(255) null,
change_type varchar(255) null,
comment varchar(255) null,
modified_by varchar(255) null,
modified_string varchar(255) null,
constraint prop_flow_request_details_pk primary key(request_detail_id));