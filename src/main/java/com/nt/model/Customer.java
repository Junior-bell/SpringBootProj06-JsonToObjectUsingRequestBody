package com.nt.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails.Address;

import lombok.Data;

@Data
public class Customer {

	private Integer cno;
	private String cname;
	private String[] favcolors;
	private List<String> academics;
	private Set<Long> phoneNumber;
	private Map<String,Double> billdetails;
	private Address address;
}
