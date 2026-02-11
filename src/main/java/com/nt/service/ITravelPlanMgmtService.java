//ITravelPlanMgmtService.java
package com.nt.service;

import java.util.List;
import java.util.Map;

import com.nt.entity.TravelPlan;

public interface ITravelPlanMgmtService {

	public String registerTravelPlan(TravelPlan travelPlan); //save operation
	public Map<Integer,String> getTravelPlanCategories(); //for select operation
	public List<TravelPlan> showAllTravelPlans(); //select operations
	public TravelPlan showTravelPlanById(Integer travelPlanId);//for edit operation form launch (to show existing record for editing)
	public String updateTravelPlan(TravelPlan travelPlan); //for edit operation submit
	public String deleteTravelPlan(Integer planId); //for delete operation (hard deletion)
	public String changeTravelPlanStatus(Integer planId,String status); // for soft deletion activity
	
}
