package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCommonDescForPayLevelRes extends AndroidMessage<GetCommonDescForPayLevelRes, Builder> {
    public static final ProtoAdapter<GetCommonDescForPayLevelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCommonDescForPayLevelRes> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG_CONTENT = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> icon_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg_content;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "net.ihago.money.api.paylevel.HighlightTxtInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<HighlightTxtInfo> txt_info;

    public static final class Builder extends Message.Builder<GetCommonDescForPayLevelRes, Builder> {
        public Map<String, String> icon_info;
        public String jump_url;
        public String msg_content;
        public Result result;
        public long sequence;
        public List<HighlightTxtInfo> txt_info;

        public Builder() {
            this.txt_info = Internal.newMutableList();
            this.icon_info = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCommonDescForPayLevelRes build() {
            return new GetCommonDescForPayLevelRes(this.result, Long.valueOf(this.sequence), this.msg_content, this.jump_url, this.txt_info, this.icon_info, super.buildUnknownFields());
        }

        public Builder icon_info(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_info = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg_content(String r1) {
            this.msg_content = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder txt_info(List<HighlightTxtInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.txt_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCommonDescForPayLevelRes> r0 = ProtoAdapter.newMessageAdapter(GetCommonDescForPayLevelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetCommonDescForPayLevelRes(Result r9, Long r10, String r11, String r12, List<HighlightTxtInfo> r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetCommonDescForPayLevelRes(Result r2, Long r3, String r4, String r5, List<HighlightTxtInfo> r6, Map<String, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.sequence = r3;
        this.msg_content = r4;
        this.jump_url = r5;
        this.txt_info = Internal.immutableCopyOf("txt_info", r6);
        this.icon_info = Internal.immutableCopyOf("icon_info", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCommonDescForPayLevelRes) == true) goto L8;
        return false;
    L8:
        GetCommonDescForPayLevelRes r6 = (GetCommonDescForPayLevelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.msg_content, r6.msg_content) == false) goto L23;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        if (this.txt_info.equals(r6.txt_info) == false) goto L23;
        if (this.icon_info.equals(r6.icon_info) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg_content;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((r11 + r3) * 37) + this.txt_info.hashCode()) * 37) + this.icon_info.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.sequence = this.sequence.longValue();
        r0.msg_content = this.msg_content;
        r0.jump_url = this.jump_url;
        r0.txt_info = Internal.copyOf(this.txt_info);
        r0.icon_info = Internal.copyOf(this.icon_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
