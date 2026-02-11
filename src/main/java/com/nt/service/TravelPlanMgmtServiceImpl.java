//TravelPlanMgmtServiceImpl.java
package com.nt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

	@Override
	public String registerTravelPlan(TravelPlan travelPlan) {
		//save the object
		TravelPlan saved = travelPlanRepo.save(travelPlan);
		/*
		 * if(saved.getPlanId()!=null) { return
		 * "Travel Plan is saved with Id value :: "+saved.getPlanId(); }else { return
		 * "Problem in saving the Travel Plan"; }
		 */
		return saved.getPlanId()!=null
				? "Travel Plan is saved with Id value :: "+saved.getPlanId() 
				: "Problen in saving the Travel Plan";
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
		return travelPlanRepo.findById(travelPlanId).orElseThrow(()->new IllegalArgumentException("Travel plan id not found"));
	}

	@Override
	public String updateTravelPlan(TravelPlan travelPlan) {
		Optional<TravelPlan> opt = travelPlanRepo.findById(travelPlan.getPlanId());
		if(opt.isPresent()) {
			travelPlanRepo.save(travelPlan);
			return "Travel Plan - "+travelPlan.getPlanId()+" is updated";
		}else {
			return "Travel Plan - "+travelPlan.getPlanId()+" is not found";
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
			return "Travel Plan - "+planId+" is deleted";
		}else {
			return "Travel Plan - "+planId+" is not found";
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
			return "Travel Plan - "+planId+" status is changed";
		}else {
			return "Travel Plan - "+planId+" is not found for updation";
		}
//		return null;
	}

}
