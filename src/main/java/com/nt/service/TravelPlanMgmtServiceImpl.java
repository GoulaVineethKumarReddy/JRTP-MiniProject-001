//TravelPlanMgmtServiceImpl.java
package com.nt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.config.AppConfigProperties;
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
		//save the object
		TravelPlan saved = travelPlanRepo.save(travelPlan);
		/*
		 * if(saved.getPlanId()!=null) { return
		 * "Travel Plan is saved with Id value :: "+saved.getPlanId(); }else { return
		 * "Problem with saving the Travel Plan"; }
		 */
		return saved.getPlanId()!=null
				? messages.get("save-success")
						// "Travel Plan is saved with Id value :: "+saved.getPlanId() 
				: messages.get("save-failure");
					//"Problem in saving the Travel Plan";
	}

	@Override
	public Map<Integer, String> getTravelPlanCategories() {
		//get All Travel Plan Categories
		List<PlanCategory> list = planCategoryRepo.findAll();
		Map<Integer,String> categoriesMap = new HashMap<Integer, String>();
		
		list.forEach(category -> {
			categoriesMap.put(category.getCategory_id(), category.getCategory_name());
		});
		
//		list.stream()
//			.forEach(planCategory -> categoriesMap.put(planCategory.getCategory_id(), planCategory.getCategory_name()));
		
		return categoriesMap;
	}

	@Override
	public List<TravelPlan> showAllTravelPlans() {
		return travelPlanRepo.findAll();
	}

	@Override
	public TravelPlan showTravelPlanById(Integer travelPlanId) {
		/*
		 * Optional<TravelPlan> opt = travelPlanRepo.findById(travelPlanId);
		 * if(opt.isPresent()) { return opt.get(); }else { throw new
		 * IllegalArgumentException("plan id not found"); }
		 */
		return travelPlanRepo.findById(travelPlanId).orElseThrow(()->new IllegalArgumentException(messages.get("find-by-id-failure")));
	}

	@Override
	public String updateTravelPlan(TravelPlan travelPlan) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(travelPlan.getPlanId());
		if(opt.isPresent()) {
			travelPlanRepo.save(travelPlan);
			return messages.get("update-success");
				//"Travel Plan - "+travelPlan.getPlanId()+" is updated";
		}else {
			return messages.get("update-failure");
				//"Travel Plan - "+travelPlan.getPlanId()+" is not found for updation";
		}
		/*
		 * //update the object TravelPlan updated = travelPlanRepo.save(travelPlan);
		 * return updated.getPlanId()+" - Travel Plan is updated";
		 */
	}

	@Override
	public String deleteTravelPlan(Integer planId) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(planId);
		if(opt.isPresent()) {
			travelPlanRepo.deleteById(planId);
			return messages.get("delete-success");
				//"Travel Plan - "+planId+" is deleted";
		}else {
			return messages.get("delete-failure");
				//Travel Plan - "+planId+" is not found for deletion";
		}
//		return null;
	}

	@Override
	public String changeTravelPlanStatus(Integer planId, String status) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(planId);
		if(opt.isPresent()) {
			TravelPlan travelPlan = opt.get();
			travelPlan.setActiveSW(status);
			travelPlanRepo.save(travelPlan);
			return messages.get("change-status-success");
				//"Travel Plan - "+planId+" status is changed";
		}else {
			return messages.get("change-status-failure");
				//"Travel Plan - "+planId+" is not found for changing";
		}
//		return null;
	}

}
