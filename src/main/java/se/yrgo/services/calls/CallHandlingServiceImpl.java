package se.yrgo.services.calls;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import se.yrgo.domain.Action;
import se.yrgo.domain.Call;
import se.yrgo.services.customers.CustomerManagementService;
import se.yrgo.services.customers.CustomerNotFoundException;
import se.yrgo.services.diary.DiaryManagementService;

@Service("callHandling")
@Transactional
public class CallHandlingServiceImpl implements CallHandlingService {

	private CustomerManagementService customerManagementService;
	private DiaryManagementService diaryManagementService;

	@Override
	public void recordCall(String customerId, Call newCall, Collection<Action> actions) throws CustomerNotFoundException {
		customerManagementService.recordCall(customerId, newCall);

		for (Action action : actions) {
			diaryManagementService.recordAction(action);
		}
	}

	@Autowired
	public void setCustomerManagementService(CustomerManagementService customerManagementService) {
		this.customerManagementService = customerManagementService;
	}

	@Autowired
	public void setDiaryManagementService(DiaryManagementService diaryManagementService) {
		this.diaryManagementService = diaryManagementService;
	}
}