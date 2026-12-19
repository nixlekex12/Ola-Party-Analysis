package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NtAudioMatchCard extends AndroidMessage<NtAudioMatchCard, Builder> {
    public static final ProtoAdapter<NtAudioMatchCard> ADAPTER = null;
    public static final Parcelable.Creator<NtAudioMatchCard> CREATOR = null;
    public static final String DEFAULT_AUDIO = "";
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String audio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "net.ihago.room.api.rrec.NtAudioMatchCardBarrage#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<NtAudioMatchCardBarrage> barrage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer sex;

    public static final class Builder extends Message.Builder<NtAudioMatchCard, Builder> {
        public String audio;
        public String avatar;
        public List<NtAudioMatchCardBarrage> barrage;
        public String cid;
        public String nick;
        public int sex;

        public Builder() {
            this.barrage = Internal.newMutableList();
        }

        public Builder audio(String r1) {
            this.audio = r1;
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder barrage(List<NtAudioMatchCardBarrage> r1) {
            Internal.checkElementsNotNull(r1);
            this.barrage = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NtAudioMatchCard build() {
            return new NtAudioMatchCard(this.cid, this.avatar, this.audio, this.barrage, this.nick, Integer.valueOf(this.sex), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NtAudioMatchCard> r0 = ProtoAdapter.newMessageAdapter(NtAudioMatchCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0;
    }

    public NtAudioMatchCard(String r9, String r10, String r11, List<NtAudioMatchCardBarrage> r12, String r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public NtAudioMatchCard(String r2, String r3, String r4, List<NtAudioMatchCardBarrage> r5, String r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.avatar = r3;
        this.audio = r4;
        this.barrage = Internal.immutableCopyOf("barrage", r5);
        this.nick = r6;
        this.sex = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NtAudioMatchCard) == true) goto L8;
        return false;
    L8:
        NtAudioMatchCard r6 = (NtAudioMatchCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.audio, r6.audio) == false) goto L23;
        if (this.barrage.equals(r6.barrage) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.sex, r6.sex) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.audio;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.barrage.hashCode()) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.sex;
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
        r0.cid = this.cid;
        r0.avatar = this.avatar;
        r0.audio = this.audio;
        r0.barrage = Internal.copyOf(this.barrage);
        r0.nick = this.nick;
        r0.sex = this.sex.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
