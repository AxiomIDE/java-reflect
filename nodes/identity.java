package nodes;

// REGISTRY DOCS — delete this block when done ─────────────────────────────────
// The Javadoc comment directly above the method is extracted at publish time
// and shown in the Axiom registry as this node's description.
// Note: standard Java convention requires the public class name to match the
// filename. Consider renaming this file to Identity.java to align with
// that convention.

import axiom.AxiomContext;
import gen.Messages.ProbeMsg;
import java.util.Map;

public class Identity {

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
    public static ProbeMsg identity(AxiomContext ax, ProbeMsg input) {
        ax.log().info("identity handling", Map.of());
        // Echo the input through so the downstream conditional edge evaluates
        // against this node's output (text) and ReflectionProbe can run.
        return ProbeMsg.newBuilder()
            .setText(input.getText())
            .setValue(input.getValue())
            .build();
    }
}
