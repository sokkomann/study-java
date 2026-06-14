package com.app.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.config.DBConnecter;
import com.app.domain.CarVO;
import com.app.enumeration.Status;

public class CarDAO {
	private Connection connection;
	private PreparedStatement preparedStatement;
	private ResultSet resultSet;

	public void save(CarVO car) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("insert into tbl_car ");
		stringBuilder.append("(car_brand, car_model, car_price, car_status) ");
		stringBuilder.append("values(?, ?, ?, ?)");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, car.getCarBrand()); 
			preparedStatement.setString(2, car.getCarModel());
			preparedStatement.setLong(3, car.getCarPrice());
			preparedStatement.setString(4, car.getCarStatus().getValue());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("save(CarVO) SQL 오류");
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

	public void setCar(CarVO car) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("update tbl_car ");
		stringBuilder.append("set car_price = ?, car_status = ? ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();

		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, car.getCarPrice());
			preparedStatement.setString(2, car.getCarStatus().getValue());
			preparedStatement.setLong(3, car.getId());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("setCar(CarVO) SQL 오류");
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

	public void setStatus(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("update tbl_car ");
		stringBuilder.append("set car_status = ? ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, Status.DISABLE.getValue());
			preparedStatement.setLong(2, id);

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("setStatus(Long) SQL 오류");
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

	public void delete(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("delete from tbl_car ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			connection.setAutoCommit(false);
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

	public Optional<CarVO> findById(Long id) {
		CarVO car = new CarVO();
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder
				.append("select id, car_brand, car_model, car_price, car_status, car_created_date, car_updated_date ");
		stringBuilder.append("from tbl_car ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);

			resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				car = new CarVO();

				car.setId(resultSet.getLong("id"));
				car.setCarBrand(resultSet.getString("car_brand"));
				car.setCarModel(resultSet.getString("car_model"));
				car.setCarPrice(resultSet.getLong("car_price"));
				car.setCarStatus(resultSet.getString("car_status"));
				car.setCreatedDate(resultSet.getString("car_created_date"));
				car.setUpdatedDate(resultSet.getString("car_updated_date"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("findById(Long) SQL 오류");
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
		return Optional.ofNullable(car);
	}

	public List<CarVO> findAll() {
		List<CarVO> cars = new ArrayList<CarVO>();
		CarVO car = new CarVO();
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder
				.append("select id, car_brand, car_model, car_price, car_status, car_created_date, car_updated_date ");
		stringBuilder.append("from tbl_car");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();

		try {
			preparedStatement = connection.prepareStatement(query);
			resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				car = new CarVO();

				car.setId(resultSet.getLong("id"));
				car.setCarBrand(resultSet.getString("car_brand"));
				car.setCarModel(resultSet.getString("car_model"));
				car.setCarPrice(resultSet.getLong("car_price"));
				car.setCarStatus(resultSet.getString("car_status"));
				car.setCreatedDate(resultSet.getString("car_created_date"));
				car.setUpdatedDate(resultSet.getString("car_updated_date"));
				
				cars.add(car);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("findAll() SQL 오류");
		} finally {
	         try {
	             if(preparedStatement != null) {
	                preparedStatement.close();
	             }
	             if(connection != null) {
	                connection.close();
	             }
	          } catch (SQLException e) {
	             e.printStackTrace();
	             throw new RuntimeException();
	          }
		}
		return cars;
	}
}
