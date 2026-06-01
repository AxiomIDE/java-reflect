package nodes;

// REGISTRY DOCS — delete this block when done ─────────────────────────────────
// The Javadoc comment directly above the method is extracted at publish time
// and shown in the Axiom registry as this node's description.
// Note: standard Java convention requires the public class name to match the
// filename. Consider renaming this file to ReflectionProbe.java to align with
// that convention.

import axiom.AxiomContext;
import gen.Messages.ProbeMsg;
import java.util.Map;

public class ReflectionProbe {

    /**
     * TODO: replace with your description — this Javadoc is extracted at
     * publish time and shown in the Axiom registry as this node's documentation.
     *
     * <p>{@code ax} is the AxiomContext (ADR-001): every platform capability is
     * reached through it — {@code ax.log()}, {@code ax.secrets()},
     * {@code ax.agent()}, {@code ax.reflection()}, {@code ax.mutation()}. Node
     * code never talks to the platform directly.
     *
     * @param ax    The AxiomContext: logging, secrets, agent memory, reflection, mutation.
     * @param input The decoded ProbeMsg for this invocation.
     */
    public static ProbeMsg reflectionProbe(AxiomContext ax, ProbeMsg input) {
        ax.log().info("reflectionProbe handling", Map.of());

        // ADR-055 / GAP-4: read the running flow graph and surface the dispatch
        // condition of the first conditional edge — field:op:operands — exactly
        // as the SDK materialized it from the worker's reflection bundle. Proves
        // the condition_summary reached the node SDK intact (L3.8).
        String summary = "cond=NONE";
        for (AxiomContext.ReflectionEdge edge : ax.reflection().flow().edges()) {
            AxiomContext.ConditionSummary cs = edge.conditionSummary();
            if (cs != null) {
                summary = cs.field() + ":" + cs.op() + ":" + String.join(",", cs.operands());
                break;
            }
        }
        return ProbeMsg.newBuilder().setText(summary).setValue(input.getValue()).build();
    }
}
