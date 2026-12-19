package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class PluginInfo extends AndroidMessage<PluginInfo, Builder> {
    public static final ProtoAdapter<PluginInfo> ADAPTER = null;
    public static final Parcelable.Creator<PluginInfo> CREATOR = null;
    public static final String DEFAULT_CTX = "";
    public static final String DEFAULT_EXT = "";
    public static final String DEFAULT_PID = "";
    public static final Long DEFAULT_TEMPL = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long templ;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ver;

    public static final class Builder extends Message.Builder<PluginInfo, Builder> {
        public String ctx;
        public String ext;
        public String pid;
        public long templ;
        public int type;
        public long ver;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public PluginInfo build() {
            return new PluginInfo(Integer.valueOf(this.type), this.pid, Long.valueOf(this.ver), Long.valueOf(this.templ), this.ctx, this.ext, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder ctx(String r1) {
            this.ctx = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder templ(Long r3) {
            this.templ = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PluginInfo> r0 = ProtoAdapter.newMessageAdapter(PluginInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_VER = 0L;
        DEFAULT_TEMPL = 0L;
    }

    public PluginInfo(Integer r9, String r10, Long r11, Long r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PluginInfo(Integer r2, String r3, Long r4, Long r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.pid = r3;
        this.ver = r4;
        this.templ = r5;
        this.ctx = r6;
        this.ext = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PluginInfo) == true) goto L8;
        return false;
    L8:
        PluginInfo r6 = (PluginInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.pid, r6.pid) == false) goto L23;
        if (Internal.equals(this.ver, r6.ver) == false) goto L23;
        if (Internal.equals(this.templ, r6.templ) == false) goto L23;
        if (Internal.equals(this.ctx, r6.ctx) == false) goto L23;
        if (Internal.equals(this.ext, r6.ext) == false) goto L23;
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
        String r6 = this.pid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ver;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.templ;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ctx;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.ext;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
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
        r0.pid = this.pid;
        r0.ver = this.ver.longValue();
        r0.templ = this.templ.longValue();
        r0.ctx = this.ctx;
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
