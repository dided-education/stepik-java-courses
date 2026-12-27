<#function cell text>
    <#return text?replace("&", "&amp;")?replace("<", "&lt;")?replace(">", "&gt;")
        ?replace("|", "&#124;")?replace("\r\n", "\n")?replace("\n", "<br>")>
</#function>
<#assign description = task.description?trim>
<#assign parts = description?matches(r"(?s)^(.*?)\s*Суть:\s*(.*?)\s*Условие:\s*(.*?)(?:\s*Пример:\s*(.*))?$")>
<#if parts && parts?groups[1]?trim?has_content>
#### ${parts?groups[1]?trim}

**Суть:** ${parts?groups[2]?trim}

**Условие:** ${parts?groups[3]?trim}
<#if parts?groups[4]??>

_Пример:_ ${parts?groups[4]?trim}
</#if>
<#else>
#### ${task.subTopic} — шаг ${task.step?c}

${description}
</#if>

Тестовые данные:

<#list task.tests>
| № Теста | Входные данные | Выходные данные |
|---------|----------------|-----------------|
<#items as test>
| ${test?counter?c} | ${cell(test.input)} | ${cell(test.output)} |
</#items>
<#else>
Открытых примеров нет.
</#list>
