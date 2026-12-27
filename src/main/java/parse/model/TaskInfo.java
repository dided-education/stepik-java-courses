package parse.model;

import java.util.List;

public record TaskInfo(
        String topic,
        String subTopic,
        int step,
        String description,
        List<TestInfo> tests,
        String codeSample) {
}
