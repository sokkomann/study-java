package com.app.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.app.config.DBConnecter;
import com.app.domain.RegistrationVO;
import com.app.dto.RegistrationDTO;

public class RegistrationDAO {
	private Connection connection;
	private PreparedStatement preparedStatement;
	private ResultSet resultSet;

	public void save(RegistrationVO registration) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("insert into tbl_registration ");
		stringBuilder.append("(car_id, owner_id) ");
		stringBuilder.append("values(?, ?)");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();

		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, registration.getCarId());
			preparedStatement.setLong(2, registration.getOwnerId());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("save(RegistrationVO) SQL 오류");
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				if (preparedStatement != null) {
					preparedStatement.close();
				}
				if (connection != null) {
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
				throw new RuntimeException();
			}
		}
	}

	public void setRegistration(RegistrationVO registration) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("update tbl_registration ");
		stringBuilder.append("set car_id = ?, owner_id = ? ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, registration.getCarId());
			preparedStatement.setLong(2, registration.getOwnerId());
			preparedStatement.setLong(3, registration.getId());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("setRegistration(RegistrationVO) SQL 오류");
		} finally {
			try {
				if (preparedStatement != null) {
					preparedStatement.close();
				}
				if (connection != null) {
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
				throw new RuntimeException();
			}
		}
	}

//	중고차의 자동차 등록증 id(PK)는 수정보다는 지우고 추가하는게 낫지않을까?
//	그래서 그냥 지우는게 낫지않을까?
	public void delete(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("delete from tbl_registration ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("delete(Long) SQL 오류");
		} finally {
			try {
				if (preparedStatement != null) {
					preparedStatement.close();
				}
				if (connection != null) {
					connection.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
				throw new RuntimeException();
			}
		}
	}
	public Optional<RegistrationDTO> findById(Long id) {
		RegistrationDTO registrationDTO = null;
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("select ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		
		
		
		
		
		
		
		
		
		
		
		return Optional.ofNullable(registrationDTO);
	}
}

















