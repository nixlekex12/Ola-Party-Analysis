package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameVo extends AndroidMessage<GameVo, Builder> {
    public static final ProtoAdapter<GameVo> ADAPTER = null;
    public static final Parcelable.Creator<GameVo> CREATOR = null;
    public static final String DEFAULT_BIG_PIC = "";
    public static final String DEFAULT_BIG_PIC_FOR_SELECTED = "";
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String big_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String big_pic_for_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    public static final class Builder extends Message.Builder<GameVo, Builder> {
        public String big_pic;
        public String big_pic_for_selected;
        public String gid;

        public Builder() {
        }

        public Builder big_pic(String r1) {
            this.big_pic = r1;
            return this;
        }

        public Builder big_pic_for_selected(String r1) {
            this.big_pic_for_selected = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameVo build() {
            return new GameVo(this.gid, this.big_pic, this.big_pic_for_selected, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameVo> r0 = ProtoAdapter.newMessageAdapter(GameVo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameVo(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameVo(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.big_pic = r3;
        this.big_pic_for_selected = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameVo) == true) goto L8;
        return false;
    L8:
        GameVo r6 = (GameVo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (Internal.equals(this.big_pic, r6.big_pic) == false) goto L17;
        if (Internal.equals(this.big_pic_for_selected, r6.big_pic_for_selected) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.big_pic;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.big_pic_for_selected;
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
        r0.gid = this.gid;
        r0.big_pic = this.big_pic;
        r0.big_pic_for_selected = this.big_pic_for_selected;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
