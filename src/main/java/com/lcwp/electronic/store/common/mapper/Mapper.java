package com.lcwp.electronic.store.common.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Mapper {

	private final ModelMapper modelMapper;

	public <T> T map(Object source, Class<T> targetClass) {
		T targetObject = null;

		try {
			targetObject = modelMapper.map(source, targetClass);
		} catch (Exception e) {
			throw new RuntimeException("Error occurred while mapping objects: " + e.getMessage(), e);
		}
		return targetObject;
	}

	public <S, T> List<T> mapList(List<S> sourceList, Class<T> targetClass) {
		List<T> targetList = new ArrayList<>();

		try {
			targetList = sourceList.stream().map(source -> modelMapper.map(sourceList, targetClass))
					.collect(Collectors.toList());
		} catch (Exception e) {
			throw new RuntimeException("Error occurred while mapping list of objects: " + e.getMessage(), e);
		}
		return targetList;
	}

}
