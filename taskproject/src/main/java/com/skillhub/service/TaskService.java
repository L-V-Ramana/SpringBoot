package com.skillhub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.skillhub.Dao.TaskDao;
import com.skillhub.Dao.UserDao;
import com.skillhub.Dto.TaskDto;
import com.skillhub.exception.UserNotFound;
import com.skillhub.model.Task;

@Service
public class TaskService {
	@Autowired
	TaskDao taskDao;
	@Autowired
	TaskDto taskDto;
	
	@Autowired
	UserDao userDao;
	public ResponseEntity<List<TaskDto>> getAllTask() {
			List<Task> tasks = taskDao.findAll();
			List <TaskDto> tasksToClient= new ArrayList<>();
			for(Task task:tasks) {
				TaskDto taskDto = new TaskDto();
				taskDto.setId(task.getId());
				taskDto.setTask(task.getTask());
				tasksToClient.add(taskDto);
			}
			
		return new ResponseEntity<List<TaskDto>>(tasksToClient,HttpStatus.OK);
	}
	
	public ResponseEntity<List<TaskDto>> getAllTasksOfUser(int userId) {
			List<Task> tasksById = taskDao.findByUserId(userId);
			List<TaskDto> taskDtos = new ArrayList<TaskDto>();
			for(Task task:tasksById) {
				TaskDto taskDto = new TaskDto();
				taskDto.setId(task.getId());
				taskDto.setTask(task.getTask());
				taskDtos.add(taskDto);
			}
			if(tasksById.isEmpty()){
				return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			}else {
				return new ResponseEntity<List<TaskDto>>(taskDtos,HttpStatus.OK);
		}
	}

	public ResponseEntity<TaskDto> toSetTasksToUser(int userId, TaskDto taskDto) {
		
		
		
		if(userDao.findById(userId).isPresent()) {
			userDao.findById(userId).orElseThrow( () -> new UserNotFound(String.format("user not fount of %d", userId)));
		Task t = new Task();
		t.setId(taskDto.getId());
		t.setTask(taskDto.getTask());
		t.setUser(userDao.findById(userId).get());
		taskDao.save(t);
		return new ResponseEntity<TaskDto>(taskDto,HttpStatus.CREATED);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

}
