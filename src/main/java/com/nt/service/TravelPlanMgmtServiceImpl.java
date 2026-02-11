package com.nt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.config.AppConfigProperties;
import com.nt.constants.TravelPlanConstants;
import com.nt.entity.PlanCategory;
import com.nt.entity.TravelPlan;
import com.nt.repository.IPlanCategoryRepository;
import com.nt.repository.ITravelPlanRepository;

@Service
public class TravelPlanMgmtServiceImpl implements ITravelPlanMgmtService {
	
	@Autowired
	private ITravelPlanRepository travelPlanRepo;
	@Autowired
	private IPlanCategoryRepository planCategoryRepo;
	
	
	public Map<String,String> messages;
	
//	@Autowired //unnecessary as this is the only constructor so when when this class is autowired only this constructor will be executed
	public TravelPlanMgmtServiceImpl(AppConfigProperties props) {
		messages = props.getMessages();
		System.out.println("Messages :: "+messages);
	}

	@Override
	public String registerTravelPlan(TravelPlan travelPlan) {
		TravelPlan saved = travelPlanRepo.save(travelPlan);
		return saved.getPlanId()!=null
				? messages.get(TravelPlanConstants.SAVE_SUCCESS)
				: messages.get(TravelPlanConstants.SAVE_FAILURE);
	}

	@Override
	public Map<Integer, String> getTravelPlanCategories() {
		List<PlanCategory> list = planCategoryRepo.findAll();
		Map<Integer,String> categoriesMap = new HashMap<Integer, String>();
		
		list.forEach(category -> {
			categoriesMap.put(category.getCategory_id(), category.getCategory_name());
		});
		return categoriesMap;
	}

	@Override
	public List<TravelPlan> showAllTravelPlans() {
		return travelPlanRepo.findAll();
	}

	@Override
	public TravelPlan showTravelPlanById(Integer travelPlanId) {
		return travelPlanRepo.findById(travelPlanId).orElseThrow(()->new IllegalArgumentException(messages.get(TravelPlanConstants.FIND_BY_ID_FAILURE)));
	}

	@Override
	public String updateTravelPlan(TravelPlan travelPlan) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(travelPlan.getPlanId());
		if(opt.isPresent()) {
			travelPlanRepo.save(travelPlan);
			return messages.get(TravelPlanConstants.UPDATE_SUCCESS);
		}else {
			return messages.get(TravelPlanConstants.UPDATE_FAILURE);
		}
	}

	@Override
	public String deleteTravelPlan(Integer planId) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(planId);
		if(opt.isPresent()) {
			travelPlanRepo.deleteById(planId);
			return messages.get(TravelPlanConstants.DELETE_SUCCESS);
		}else {
			return messages.get(TravelPlanConstants.DELETE_FAILURE);
		}
	}

	@Override
	public String changeTravelPlanStatus(Integer planId, String status) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(planId);
		if(opt.isPresent()) {
			TravelPlan travelPlan = opt.get();
			travelPlan.setActiveSW(status);
			travelPlanRepo.save(travelPlan);
			return messages.get(TravelPlanConstants.CHANGE_STATUS_SUCCESS);
		}else {
			return messages.get(TravelPlanConstants.CHANGE_STATUS_FAILURE);
		}
	}

}
