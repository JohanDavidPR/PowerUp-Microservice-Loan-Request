package co.com.powerup.r2dbc;

import co.com.powerup.model.loanapplication.LoanApplication;
import co.com.powerup.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.powerup.r2dbc.entity.LoanApplicationEntity;
import co.com.powerup.r2dbc.helper.ReactiveAdapterOperations;
import co.com.powerup.r2dbc.repositories.MyReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        LoanApplication,
        LoanApplicationEntity,
        String,
        MyReactiveRepository
> implements LoanApplicationRepository {
    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanApplication.class));
    }

}
