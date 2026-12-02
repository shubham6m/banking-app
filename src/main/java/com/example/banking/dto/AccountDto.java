package com.example.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

//@Data
//@AllArgsConstructor
//public class AccountDto {
//		private Long id;
//		private String accountHolderName;
//		private double balance;
//}

public record AccountDto(Long id, String accountHolderName, double balance) {
	
}

/* java record class is used as the dto as it provides the that helps to 
encapsulate between the client & serv3r as we used greater than java16 version
so we can use record class there : record class has following properties : it provides various methods automatically
		1. getter/setter
		2. constructor
		3. equals
		4. hashcode
		5. toString
*/
