package okhttp3.internal.ws;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Headers;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class WebSocketExtensions {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @Nullable
    public final Integer clientMaxWindowBits;

    @JvmField
    public final boolean clientNoContextTakeover;

    @JvmField
    public final boolean perMessageDeflate;

    @JvmField
    @Nullable
    public final Integer serverMaxWindowBits;

    @JvmField
    public final boolean serverNoContextTakeover;

    @JvmField
    public final boolean unknownValues;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final WebSocketExtensions parse(@NotNull Headers r22) throws IOException {
            Intrinsics.checkNotNullParameter(r22, "responseHeaders");
            int r1 = r22.size();
            int r4 = 0;
            boolean r6 = false;
            Integer r7 = null;
            boolean r8 = false;
            Integer r9 = null;
            boolean r10 = false;
            boolean r11 = false;
        L3:
            if (r4 >= r1) goto L56;
            int r5 = r4 + 1;
            if (h.z(r22.name(r4), "Sec-WebSocket-Extensions", true) == false) goto L6;
            String r12 = r22.value(r4);
            int r13 = 0;
        L9:
            if (r13 >= r12.length()) goto L6;
            int r14 = Util.delimiterOffset$default(r12, ',', r13, 0, 4, null);
            int r2 = Util.delimiterOffset(r12, ';', r13, r14);
            String r15 = Util.trimSubstring(r12, r13, r2);
            int r3 = r2 + 1;
            if (h.z(r15, "permessage-deflate", true) == true) goto L12;
            r13 = r3;
            r11 = true;
            goto L9
        L12:
            if (r6 == false) goto L14;
            r11 = true;
        L14:
            r13 = r3;
        L15:
            if (r13 >= r14) goto L53;
            int r16 = Util.delimiterOffset(r12, ';', r13, r14);
            int r17 = Util.delimiterOffset(r12, '=', r13, r16);
            String r18 = Util.trimSubstring(r12, r13, r17);
            if (r17 >= r16) goto L19;
            String r19 = h.B0(Util.trimSubstring(r12, r17 + 1, r16), "\"");
        L20:
            r13 = r16 + 1;
            if (h.z(r18, "client_max_window_bits", true) == true) goto L22;
            if (h.z(r18, "client_no_context_takeover", true) == false) goto L37;
            if (r8 == false) goto L33;
            r11 = true;
        L33:
            if (r19 == null) goto L35;
            r11 = true;
        L35:
            r8 = true;
            goto L15
        L37:
            if (h.z(r18, "server_max_window_bits", true) == true) goto L38;
            if (h.z(r18, "server_no_context_takeover", true) == false) goto L52;
            if (r10 == false) goto L49;
            r11 = true;
        L49:
            if (r19 == null) goto L51;
            r11 = true;
        L51:
            r10 = true;
        L52:
            r11 = true;
            goto L15
        L38:
            if (r9 == null) goto L40;
            r11 = true;
        L40:
            if (r19 != null) goto L42;
            r9 = null;
        L43:
            if (r9 != null) goto L15;
        L42:
            r9 = h.n(r19);
            goto L43
        L22:
            if (r7 == null) goto L24;
            r11 = true;
        L24:
            if (r19 != null) goto L26;
            r7 = null;
        L27:
            if (r7 != null) goto L15;
        L26:
            r7 = h.n(r19);
            goto L27
        L19:
            r19 = null;
            goto L20
        L53:
            r6 = true;
        L6:
            r4 = r5;
            goto L3
        L56:
            return new WebSocketExtensions(r6, r7, r8, r9, r10, r11);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public WebSocketExtensions(boolean r1, @Nullable Integer r2, boolean r3, @Nullable Integer r4, boolean r5, boolean r6) {
        this.perMessageDeflate = r1;
        this.clientMaxWindowBits = r2;
        this.clientNoContextTakeover = r3;
        this.serverMaxWindowBits = r4;
        this.serverNoContextTakeover = r5;
        this.unknownValues = r6;
    }

    public /* synthetic */ WebSocketExtensions(boolean r6, Integer r7, boolean r8, Integer r9, boolean r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        boolean r14 = false;
    L6:
        Integer r1 = null;
        if ((r12 & 2) == 0) goto L9;
        Integer r2 = null;
    L11:
        if ((r12 & 4) == 0) goto L13;
        boolean r3 = false;
    L15:
        if ((r12 & 8) != 0) goto L19;
        r1 = r9;
    L19:
        if ((r12 & 16) == 0) goto L21;
        boolean r4 = false;
    L23:
        if ((r12 & 32) == 0) goto L25;
        boolean r15 = false;
    L26:
        this(r14, r2, r3, r1, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L13:
        r3 = r8;
        goto L15
    L9:
        r2 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L6
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions r4, boolean r5, Integer r6, boolean r7, Integer r8, boolean r9, boolean r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.perMessageDeflate;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.clientMaxWindowBits;
    L8:
        Integer r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.clientNoContextTakeover;
    L11:
        boolean r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.serverMaxWindowBits;
    L14:
        Integer r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.serverNoContextTakeover;
    L17:
        boolean r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.unknownValues;
    L20:
        boolean r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    @Nullable
    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    @Nullable
    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    @NotNull
    public final WebSocketExtensions copy(boolean r9, @Nullable Integer r10, boolean r11, @Nullable Integer r12, boolean r13, boolean r14) {
        return new WebSocketExtensions(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebSocketExtensions) == true) goto L8;
        return false;
    L8:
        WebSocketExtensions r6 = (WebSocketExtensions) r5;
        if (this.perMessageDeflate == r6.perMessageDeflate) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.clientMaxWindowBits, r6.clientMaxWindowBits) == true) goto L15;
        return false;
    L15:
        if (this.clientNoContextTakeover == r6.clientNoContextTakeover) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.serverMaxWindowBits, r6.serverMaxWindowBits) == true) goto L21;
        return false;
    L21:
        if (this.serverNoContextTakeover == r6.serverNoContextTakeover) goto L24;
        return false;
    L24:
        if (this.unknownValues == r6.unknownValues) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean r0 = this.perMessageDeflate;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        Integer r4 = this.clientMaxWindowBits;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.clientNoContextTakeover;
        ?? r9 = r8;
        if (r8 == false) goto L12;
        r9 = 1;
    L12:
        int r10 = (r7 + r9) * 31;
        Integer r11 = this.serverMaxWindowBits;
        if (r11 == null) goto L16;
        r5 = r11.hashCode();
    L16:
        int r12 = (r10 + r5) * 31;
        boolean r13 = this.serverNoContextTakeover;
        ?? r14 = r13;
        if (r13 == false) goto L19;
        r14 = 1;
    L19:
        int r15 = (r12 + r14) * 31;
        boolean r16 = this.unknownValues;
        if (r16 == true) goto L24;
        r1 = r16;
    L24:
        return r15 + r1;
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final boolean noContextTakeover(boolean r1) {
        if (r1 == false) goto L5;
        return this.clientNoContextTakeover;
    L5:
        return this.serverNoContextTakeover;
    }

    @NotNull
    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }
}
