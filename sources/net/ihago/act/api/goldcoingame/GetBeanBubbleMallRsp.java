package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetBeanBubbleMallRsp extends AndroidMessage<GetBeanBubbleMallRsp, Builder> {
    public static final ProtoAdapter<GetBeanBubbleMallRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetBeanBubbleMallRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_POPUP = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final Integer DEFAULT_POPUP_NUMBER = null;
    public static final String DEFAULT_TIP_TXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer popup_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String tip_txt;

    public static final class Builder extends Message.Builder<GetBeanBubbleMallRsp, Builder> {
        public BaseRsp base;
        public List<String> game_id;
        public boolean is_popup;
        public String pic_url;
        public int popup_number;
        public String tip_txt;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBeanBubbleMallRsp build() {
            return new GetBeanBubbleMallRsp(this.base, Boolean.valueOf(this.is_popup), this.pic_url, this.tip_txt, this.game_id, Integer.valueOf(this.popup_number), super.buildUnknownFields());
        }

        public Builder game_id(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }

        public Builder is_popup(Boolean r1) {
            this.is_popup = r1.booleanValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder popup_number(Integer r1) {
            this.popup_number = r1.intValue();
            return this;
        }

        public Builder tip_txt(String r1) {
            this.tip_txt = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBeanBubbleMallRsp> r0 = ProtoAdapter.newMessageAdapter(GetBeanBubbleMallRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_POPUP = Boolean.FALSE;
        DEFAULT_POPUP_NUMBER = 0;
    }

    public GetBeanBubbleMallRsp(BaseRsp r9, Boolean r10, String r11, String r12, List<String> r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetBeanBubbleMallRsp(BaseRsp r2, Boolean r3, String r4, String r5, List<String> r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.base = r2;
        this.is_popup = r3;
        this.pic_url = r4;
        this.tip_txt = r5;
        this.game_id = Internal.immutableCopyOf("game_id", r6);
        this.popup_number = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBeanBubbleMallRsp) == true) goto L8;
        return false;
    L8:
        GetBeanBubbleMallRsp r6 = (GetBeanBubbleMallRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L23;
        if (Internal.equals(this.is_popup, r6.is_popup) == false) goto L23;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L23;
        if (Internal.equals(this.tip_txt, r6.tip_txt) == false) goto L23;
        if (this.game_id.equals(r6.game_id) == false) goto L23;
        if (Internal.equals(this.popup_number, r6.popup_number) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_popup;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pic_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.tip_txt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.game_id.hashCode()) * 37;
        Integer r15 = this.popup_number;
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
        r0.base = this.base;
        r0.is_popup = this.is_popup.booleanValue();
        r0.pic_url = this.pic_url;
        r0.tip_txt = this.tip_txt;
        r0.game_id = Internal.copyOf(this.game_id);
        r0.popup_number = this.popup_number.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
