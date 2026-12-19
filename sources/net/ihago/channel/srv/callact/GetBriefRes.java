package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBriefRes extends AndroidMessage<GetBriefRes, Builder> {
    public static final ProtoAdapter<GetBriefRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBriefRes> CREATOR = null;
    public static final String DEFAULT_OFFICIAL_LABEL = "";
    public static final String DEFAULT_THEME_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 10)
    public final ActInfo act_info;

    @WireField(adapter = "net.ihago.channel.srv.callact.InteractiveInfo#ADAPTER", tag = 12)
    public final InteractiveInfo interactive_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String official_label;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String theme_name;

    public static final class Builder extends Message.Builder<GetBriefRes, Builder> {
        public ActInfo act_info;
        public InteractiveInfo interactive_info;
        public String official_label;
        public Result result;
        public String theme_name;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBriefRes build() {
            return new GetBriefRes(this.result, this.act_info, this.theme_name, this.interactive_info, this.official_label, super.buildUnknownFields());
        }

        public Builder interactive_info(InteractiveInfo r1) {
            this.interactive_info = r1;
            return this;
        }

        public Builder official_label(String r1) {
            this.official_label = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_name(String r1) {
            this.theme_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBriefRes> r0 = ProtoAdapter.newMessageAdapter(GetBriefRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBriefRes(Result r8, ActInfo r9, String r10, InteractiveInfo r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetBriefRes(Result r2, ActInfo r3, String r4, InteractiveInfo r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.act_info = r3;
        this.theme_name = r4;
        this.interactive_info = r5;
        this.official_label = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBriefRes) == true) goto L8;
        return false;
    L8:
        GetBriefRes r6 = (GetBriefRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L21;
        if (Internal.equals(this.theme_name, r6.theme_name) == false) goto L21;
        if (Internal.equals(this.interactive_info, r6.interactive_info) == false) goto L21;
        if (Internal.equals(this.official_label, r6.official_label) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActInfo r6 = this.act_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.theme_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        InteractiveInfo r12 = this.interactive_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.official_label;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.act_info = this.act_info;
        r0.theme_name = this.theme_name;
        r0.interactive_info = this.interactive_info;
        r0.official_label = this.official_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
