package com.app.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.config.DBConnecter;
import com.app.domain.AnimalVO;
import com.app.enumeration.Condition;

public class AnimalDAO {
	private Connection connection;
	private PreparedStatement preparedStatement;
	private ResultSet resultSet;

//	동물 추가
	public void save(AnimalVO animalVO) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("insert into tbl_animal");
		stringBuilder.append("(animal_name, animal_type, animal_age, animal_height, animal_weight) ");
		stringBuilder.append("values(?, ?, ?, ?, ?)");
//		각 물음표 자리가 1번2번3번...
		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();

		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, animalVO.getAnimalName()); // 1번 물음표자리에 값담김
			preparedStatement.setString(2, animalVO.getAnimalType()); // 2번 물음표자리에 값담김
			preparedStatement.setInt(3, animalVO.getAnimalAge());
			preparedStatement.setDouble(4, animalVO.getAnimalHeight());
			preparedStatement.setDouble(5, animalVO.getAnimalWeight());
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("save(AnimalVO) SQL문 오류");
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

//	수정
	public void setAnimal(AnimalVO animalVO) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("update tbl_animal ");
		stringBuilder.append("set animal_age = ?, animal_height = ?, animal_weight = ?, animal_condition = ?, animal_gender = ? ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, animalVO.getAnimalAge());
			preparedStatement.setDouble(2, animalVO.getAnimalHeight());
			preparedStatement.setDouble(3, animalVO.getAnimalWeight());
			preparedStatement.setString(4, animalVO.getAnimalCondition().getValue());
			preparedStatement.setString(5, animalVO.getAnimalGender().getGender());
			preparedStatement.setLong(6, animalVO.getId());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("setAnimal(AnimalVO) SQL문 오류");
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

//	삭제 soft delete
	public void setCondition(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append("update tbl_animal");
		stringBuilder.append("set animal_condition = ? ");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();

		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, Condition.DEAD.getValue());
			preparedStatement.setLong(2, id);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("setCondition(Long) SQL문 오류");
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

//	hard delete
	public void delete(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;
//		hard delete라 DML딜리트
		stringBuilder.append("delete from tbl_animal");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {// delete 는 롤백이 가능 - 오토커밋 기능을 꺼서 혹시몰라 롤백할지
			connection.setAutoCommit(false);
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("delete(Long) SQL문 오류");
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

//	조회
	public Optional<AnimalVO> findById(Long id) {
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;
		AnimalVO animalVO = null;

		stringBuilder.append(
				"select id, animal_name, animal_type, animal_age, animal_height, animal_weight, animal_condition, animal_gender, animal_created_datetime, animal_updated_datetime ");
		stringBuilder.append("from tbl_animal");
		stringBuilder.append("where id = ?");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);
			resultSet = preparedStatement.executeQuery();	// 이 순간 DB는 표 형태의 결과를 Java로 줘.

			if (resultSet.next()) { // 다음 행으로 이동, 이동한 행이 존재하면 true, 없으면 false
				animalVO = new AnimalVO();
//				resultSet은 select 쿼리 결과 집합. 
				animalVO.setId(resultSet.getLong("id"));	// 현재 행에 맞는 컬럼값 가져옴
				animalVO.setAnimalName(resultSet.getString("animal_name"));
				animalVO.setAnimalType(resultSet.getString("animal_type"));
				animalVO.setAnimalAge(resultSet.getInt("animal_age"));
				animalVO.setAnimalHeight(resultSet.getDouble("animal_height"));
				animalVO.setAnimalWeight(resultSet.getDouble("animal_weight"));
				animalVO.setAnimalCondition(resultSet.getString("animal_condition"));
				animalVO.setAnimalGender(resultSet.getString("animal_gender"));
				animalVO.setCreatedDatetime(resultSet.getString("animal_created_datetime"));
				animalVO.setUpdatedDatetime(resultSet.getString("animal_updated_datetime"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("findById(Long) SQL문 오류");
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
		return Optional.ofNullable(animalVO);	// 값이 있을 수도 있고 없을 수도 있다
//		member가 있으면 감싸서 반환, 없으면 Optional.empty() 반환
	}

//	목록
	public List<AnimalVO> findall() {
		List<AnimalVO> animals = new ArrayList<AnimalVO>();
		AnimalVO animal = null;
		StringBuilder stringBuilder = new StringBuilder();
		String query = null;

		stringBuilder.append(
				"select id, animal_name, animal_type, animal_age, animal_height, animal_weight, animal_condition, animal_gender, animal_created_datetime, animal_updated_datetime ");
		stringBuilder.append("from tbl_animal");

		query = stringBuilder.toString();

		connection = DBConnecter.getConnection();
		try {
			preparedStatement = connection.prepareStatement(query);
			resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				animal = new AnimalVO();
				
				animal.setId(resultSet.getLong("id"));
				animal.setAnimalName(resultSet.getString("animal_name"));
				animal.setAnimalType(resultSet.getString("animal_type"));
				animal.setAnimalAge(resultSet.getInt("animal_age"));
				animal.setAnimalHeight(resultSet.getDouble("animal_height"));
				animal.setAnimalWeight(resultSet.getDouble("animal_weight"));
				animal.setAnimalCondition(resultSet.getString("animal_condition"));
				animal.setAnimalGender(resultSet.getString("animal_gender"));
				animal.setCreatedDatetime(resultSet.getString("animal_created_datetime"));
				animal.setUpdatedDatetime(resultSet.getString("animal_updated_datetime"));
				
				animals.add(animal);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("finall() SQL문 오류");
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

		return animals;
	}
}
