package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPopupsRes extends AndroidMessage<GetPopupsRes, Builder> {
    public static final ProtoAdapter<GetPopupsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPopupsRes> CREATOR = null;
    public static final String DEFAULT_BUBBLE_CONTENT = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String bubble_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "net.ihago.rec.srv.home.PopupList#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PopupList> popup_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPopupsRes, Builder> {
        public String bubble_content;
        public String icon_url;
        public String jump_url;
        public List<PopupList> popup_list;
        public Result result;

        public Builder() {
            this.popup_list = Internal.newMutableList();
        }

        public Builder bubble_content(String r1) {
            this.bubble_content = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPopupsRes build() {
            return new GetPopupsRes(this.result, this.popup_list, this.icon_url, this.bubble_content, this.jump_url, super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder popup_list(List<PopupList> r1) {
            Internal.checkElementsNotNull(r1);
            this.popup_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPopupsRes> r0 = ProtoAdapter.newMessageAdapter(GetPopupsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPopupsRes(Result r8, List<PopupList> r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPopupsRes(Result r2, List<PopupList> r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.popup_list = Internal.immutableCopyOf("popup_list", r3);
        this.icon_url = r4;
        this.bubble_content = r5;
        this.jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPopupsRes) == true) goto L8;
        return false;
    L8:
        GetPopupsRes r6 = (GetPopupsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.popup_list.equals(r6.popup_list) == false) goto L21;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L21;
        if (Internal.equals(this.bubble_content, r6.bubble_content) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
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
        int r5 = (((r1 + r4) * 37) + this.popup_list.hashCode()) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bubble_content;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.popup_list = Internal.copyOf(this.popup_list);
        r0.icon_url = this.icon_url;
        r0.bubble_content = this.bubble_content;
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
