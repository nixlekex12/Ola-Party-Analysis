package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class IMMsgSection extends AndroidMessage<IMMsgSection, Builder> {
    public static final ProtoAdapter<IMMsgSection> ADAPTER = null;
    public static final Parcelable.Creator<IMMsgSection> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_EXTENTION = "";
    public static final String DEFAULT_JUMP = "";
    public static final String DEFAULT_TRANS = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extention;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, Integer> link_security_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String trans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<IMMsgSection, Builder> {
        public String color;
        public String content;
        public String extention;
        public String jump;
        public Map<String, Integer> link_security_level;
        public String trans;
        public int type;

        public Builder() {
            this.link_security_level = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public IMMsgSection build() {
            return new IMMsgSection(Integer.valueOf(this.type), this.color, this.content, this.extention, this.jump, this.trans, this.link_security_level, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder extention(String r1) {
            this.extention = r1;
            return this;
        }

        public Builder jump(String r1) {
            this.jump = r1;
            return this;
        }

        public Builder link_security_level(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.link_security_level = r1;
            return this;
        }

        public Builder trans(String r1) {
            this.trans = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IMMsgSection> r0 = ProtoAdapter.newMessageAdapter(IMMsgSection.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public IMMsgSection(Integer r10, String r11, String r12, String r13, String r14, String r15, Map<String, Integer> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IMMsgSection(Integer r2, String r3, String r4, String r5, String r6, String r7, Map<String, Integer> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.type = r2;
        this.color = r3;
        this.content = r4;
        this.extention = r5;
        this.jump = r6;
        this.trans = r7;
        this.link_security_level = Internal.immutableCopyOf("link_security_level", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMMsgSection) == true) goto L8;
        return false;
    L8:
        IMMsgSection r6 = (IMMsgSection) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.color, r6.color) == false) goto L25;
        if (Internal.equals(this.content, r6.content) == false) goto L25;
        if (Internal.equals(this.extention, r6.extention) == false) goto L25;
        if (Internal.equals(this.jump, r6.jump) == false) goto L25;
        if (Internal.equals(this.trans, r6.trans) == false) goto L25;
        if (this.link_security_level.equals(r6.link_security_level) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.color;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.content;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.extention;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.trans;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this.link_security_level.hashCode();
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.color = this.color;
        r0.content = this.content;
        r0.extention = this.extention;
        r0.jump = this.jump;
        r0.trans = this.trans;
        r0.link_security_level = Internal.copyOf(this.link_security_level);
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
