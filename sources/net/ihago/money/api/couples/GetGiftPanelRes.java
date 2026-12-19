package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftPanelRes extends AndroidMessage<GetGiftPanelRes, Builder> {
    public static final ProtoAdapter<GetGiftPanelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftPanelRes> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String text;

    public static final class Builder extends Message.Builder<GetGiftPanelRes, Builder> {
        public List<UserInfo> info;
        public String jump_url;
        public Result result;
        public String text;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftPanelRes build() {
            return new GetGiftPanelRes(this.result, this.info, this.jump_url, this.text, super.buildUnknownFields());
        }

        public Builder info(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftPanelRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftPanelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGiftPanelRes(Result r7, List<UserInfo> r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGiftPanelRes(Result r2, List<UserInfo> r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.info = Internal.immutableCopyOf("info", r3);
        this.jump_url = r4;
        this.text = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftPanelRes) == true) goto L8;
        return false;
    L8:
        GetGiftPanelRes r6 = (GetGiftPanelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.info.equals(r6.info) == false) goto L19;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.info.hashCode()) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.info = Internal.copyOf(this.info);
        r0.jump_url = this.jump_url;
        r0.text = this.text;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
