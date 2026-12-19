package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ShareEvent extends AndroidMessage<ShareEvent, Builder> {
    public static final ProtoAdapter<ShareEvent> ADAPTER = null;
    public static final Parcelable.Creator<ShareEvent> CREATOR = null;
    public static final String DEFAULT_APP = "";
    public static final String DEFAULT_CONTENT = "";
    public static final Long DEFAULT_EVENT_TYPE = null;
    public static final Boolean DEFAULT_IN_APP = null;
    public static final String DEFAULT_THIRD_APP = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long event_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean in_app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> receivers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String third_app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ShareEvent, Builder> {
        public String app;
        public String content;
        public long event_type;
        public boolean in_app;
        public List<Long> receivers;
        public String third_app;
        public long uid;

        public Builder() {
            this.receivers = Internal.newMutableList();
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareEvent build() {
            return new ShareEvent(Long.valueOf(this.uid), Long.valueOf(this.event_type), Boolean.valueOf(this.in_app), this.app, this.third_app, this.receivers, this.content, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder event_type(Long r3) {
            this.event_type = r3.longValue();
            return this;
        }

        public Builder in_app(Boolean r1) {
            this.in_app = r1.booleanValue();
            return this;
        }

        public Builder receivers(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.receivers = r1;
            return this;
        }

        public Builder third_app(String r1) {
            this.third_app = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ShareEvent> r0 = ProtoAdapter.newMessageAdapter(ShareEvent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_EVENT_TYPE = 0L;
        DEFAULT_IN_APP = Boolean.FALSE;
    }

    public ShareEvent(Long r10, Long r11, Boolean r12, String r13, String r14, List<Long> r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ShareEvent(Long r2, Long r3, Boolean r4, String r5, String r6, List<Long> r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.event_type = r3;
        this.in_app = r4;
        this.app = r5;
        this.third_app = r6;
        this.receivers = Internal.immutableCopyOf("receivers", r7);
        this.content = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareEvent) == true) goto L8;
        return false;
    L8:
        ShareEvent r6 = (ShareEvent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.event_type, r6.event_type) == false) goto L25;
        if (Internal.equals(this.in_app, r6.in_app) == false) goto L25;
        if (Internal.equals(this.app, r6.app) == false) goto L25;
        if (Internal.equals(this.third_app, r6.third_app) == false) goto L25;
        if (this.receivers.equals(r6.receivers) == false) goto L25;
        if (Internal.equals(this.content, r6.content) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.event_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.in_app;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.app;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.third_app;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.receivers.hashCode()) * 37;
        String r18 = this.content;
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
        r0.uid = this.uid.longValue();
        r0.event_type = this.event_type.longValue();
        r0.in_app = this.in_app.booleanValue();
        r0.app = this.app;
        r0.third_app = this.third_app;
        r0.receivers = Internal.copyOf(this.receivers);
        r0.content = this.content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
