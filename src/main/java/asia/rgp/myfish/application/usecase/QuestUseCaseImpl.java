package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.adapter.out.persistence.UserQuestRepository;
import asia.rgp.myfish.adapter.out.persistence.QuestTemplateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.UUID;

@Service
public class QuestUseCaseImpl {
    private static final Logger logger = LoggerFactory.getLogger(QuestUseCaseImpl.class);
    private final UserQuestRepository userQuestRepository;
    private final QuestTemplateRepository questTemplateRepository;

    public QuestUseCaseImpl(UserQuestRepository userQuestRepository, QuestTemplateRepository questTemplateRepository) {
        this.userQuestRepository = userQuestRepository;
        this.questTemplateRepository = questTemplateRepository;
    }

    @Transactional
    public void processAction(UUID userId, String actionType) {
        logger.info("Processing action '{}' for user '{}'", actionType, userId);
        
        var activeQuests = userQuestRepository.findByUserIdAndStatus(userId, "IN_PROGRESS");
        for (var userQuest : activeQuests) {
            var templateOpt = questTemplateRepository.findById(userQuest.getQuestId());
            if (templateOpt.isPresent()) {
                var template = templateOpt.get();
                if (template.getActionType().equals(actionType)) {
                    userQuest.setProgress(userQuest.getProgress() + 1);
                    if (userQuest.getProgress() >= template.getTargetValue()) {
                        userQuest.setStatus("COMPLETED");
                        logger.info("Quest COMPLETED: {}", userQuest.getId());
                        // Có thể cộng thưởng ngay tại đây thông qua WalletUseCase nếu cần
                    }
                    userQuestRepository.save(userQuest);
                }
            }
        }
    }
}
