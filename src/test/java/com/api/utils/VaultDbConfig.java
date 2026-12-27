package com.api.utils;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.bettercloud.vault.Vault;
import com.bettercloud.vault.VaultConfig;
import com.bettercloud.vault.VaultException;
import com.bettercloud.vault.response.LogicalResponse;

public class VaultDbConfig {

	private static VaultConfig vaultConfig;
	private static Vault vault;
	private static final Logger LOGGER=LogManager.getLogger(VaultDbConfig.class);
	
	static {
		
			try {
				vaultConfig=new VaultConfig().address(System.getenv("VAULT_SERVER")).token(System.getenv("VAULT_TOKEN")).build();
			} catch (VaultException e) {
				LOGGER.info("something went wrong with the vault config",e);
				e.printStackTrace();
			}
		 
 
		 vault=new Vault(vaultConfig);
	}
	private VaultDbConfig() {
		
	}
	public static String getSecret(String key) {
LogicalResponse response=null;
try {
	response = vault.logical().read("secret/phoenix/qa/database");
} catch (VaultException e) {
	LOGGER.info("something went wrong while reading the vault response",e);
	e.printStackTrace();
	return null;
}
		
		Map<String, String> data = response.getData();
		String secret=data.get(key);
		LOGGER.info("secreat found in the vault config");
		return secret;
	}
}
