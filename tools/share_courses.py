"""Gives a course without lessons of its own those of the same course in another department.

Run last: make_lessons.py and import_courses.py write index.json anew.
Only the same subject at the same level is listed. LessonFiles gives the copy its own ids.
"""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
INDEX = ROOT / "app/src/main/assets/lessons/index.json"
SAME = {
    "mgmt_y2_s1_intro": "bais_y2_s1_mgmt econ_y3_s1_intro_mgmt acc_y2_s1_mgmt mkt_y2_s1_mgmt",
    "mgmt_y3_s1_mis": "bais_y2_s1_is acc_y2_s1_is",
    "mgmt_y3_s2_brm": "bais_y3_s2_brm econ_y3_s2_res_methods acc_y3_s1_res_methods",
    "mgmt_y4_s2_innov_entrep": "bais_y4_s2_adv_entrep",
    "mgmt_y2_s1_stats1": "lscm_y2_s1_stats1 acc_y2_s1_stats econ_y2_s1_stats",
    "mgmt_y2_s2_stats2": "bais_y2_s2_stats2 lscm_y2_s2_mgr_stats acc_y2_s2_stats econ_y2_s2_stats_econ",
    "mgmt_y2_s2_mkt": "lscm_y2_s1_mkt acc_y2_s2_mkt",
    "mgmt_y2_s2_ob": "mkt_y2_s2_ob",
    "mgmt_y4_s1_or": "lscm_y4_s1_or acc_y2_s2_or",
    "mgmt_y4_s1_fin_mgmt": "mkt_y4_s1_fin",
    "mgmt_y4_s2_pm": "lscm_y4_s1_pm mkt_y3_s2_pm",
    "mgmt_y4_s2_om": "acc_y3_s2_om mkt_y4_s2_om",
    "mgmt_y4_s2_sm": "acc_y4_s2_sm",
    "acc_y2_s1_acc1": "bais_y2_s1_acc1 mgmt_y2_s2_acc1 lscm_y2_s1_acc1 econ_y2_s1_acc1 mkt_y3_s1_acc1",
    "acc_y2_s2_acc2": "bais_y2_s2_acc2 mgmt_y3_s1_acc2 lscm_y2_s2_acc2 econ_y2_s2_acc2 mkt_y3_s2_acc2",
    "acc_y3_s1_cma1": "mgmt_y3_s2_cma1 lscm_y3_s1_cma1",
    "acc_y3_s2_cost_acc2": "mgmt_y4_s1_cma2",
    "acc_y3_s1_fin_mgmt1": "lscm_y3_s2_fin1",
    "acc_y3_s1_fin_inst": "mgmt_y4_s2_fin_inst",
    "acc_y4_s1_tax": "econ_y4_s2_pub_fin",
    "econ_y2_s1_micro1": "bais_y2_s1_micro mgmt_y2_s1_micro lscm_y2_s2_micro mkt_y2_s1_micro",
    "econ_y2_s1_macro1": "mgmt_y2_s2_macro acc_y2_s1_macro",
    "econ_y3_s1_metrics1": "mgmt_y3_s1_econ_mgmt lscm_y3_s2_econometrics acc_y3_s2_econometrics",
    "bais_y3_s1_risk": "mgmt_y4_s1_risk acc_y2_s2_risk mkt_y2_s2_risk",
    "bais_y3_s1_sad": "mgmt_y3_s2_sad",
    "padm_y2_s1_orgbeh": "mgmt_y2_s1_org_theory",
    "law_y3_s1_traders": "mgmt_y3_s2_law lscm_y3_s1_law acc_y2_s2_law mkt_y2_s1_law",
    "is_y2_s1_prog1": "bais_y3_s1_prog1",
    "is_y2_s2_prog2": "bais_y4_s1_prog2",
    "is_y2_s2_net": "bais_y2_s1_net1",
    "is_y3_s1_isr": "bais_y4_s2_is_retrieval",
    "cs_y3_s1_adb": "bais_y3_s2_db2",
    "cs_y4_s1_sec": "bais_y4_s1_sec",
    "freshman_soc_history": "bais_y4_s2_hist lscm_y4_s1_hist acc_y3_s2_hist mkt_y4_s1_hist",
}

index = json.loads(INDEX.read_text())
courses = set(re.findall(r's\("([a-z_0-9]+)"', (ROOT / "app/src/main/java/com/example/data/DepartmentCurriculum.kt").read_text()))
for source, targets in SAME.items():
    for target in targets.split():
        assert target in courses, target
        assert index.get(target, index[source]) == index[source], f"{target} has lessons of its own"
        index[target] = index[source]
INDEX.write_text(json.dumps(index, indent=1, sort_keys=True))
print(f"{len(courses & set(index))} of {len(courses)} courses have lessons")
