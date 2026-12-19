package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityExtend extends AndroidMessage<CommodityExtend, Builder> {
    public static final ProtoAdapter<CommodityExtend> ADAPTER = null;
    public static final Parcelable.Creator<CommodityExtend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DExtend#ADAPTER", tag = 510)
    public final BigEmoji2DExtend big_emoji_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ChatBubble2DExtend#ADAPTER", tag = 512)
    public final ChatBubble2DExtend chat_bubble_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Coupon2DExtend#ADAPTER", tag = 511)
    public final Coupon2DExtend coupon_2D_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CustomFaceExtend#ADAPTER", tag = 12)
    public final CustomFaceExtend custom_face_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.GeneralPropExtend#ADAPTER", tag = 4)
    public final GeneralPropExtend general_prop_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Gift2DExtend#ADAPTER", tag = 505)
    public final Gift2DExtend gift_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.GiftEffect2DExtend#ADAPTER", tag = 533)
    public final GiftEffect2DExtend gift_effect_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunGiftExtend#ADAPTER", tag = 607)
    public final InfunGiftExtend gift_infun_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Hat2DExtend#ADAPTER", tag = 534)
    public final Hat2DExtend hat_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.HeadIcon2DExtend#ADAPTER", tag = 501)
    public final HeadIcon2DExtend head_icon_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InShow2DExtend#ADAPTER", tag = 503)
    public final InShow2DExtend in_show_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunBigEmoji2DExtend#ADAPTER", tag = 605)
    public final InfunBigEmoji2DExtend infun_big_emoji_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunChatBubbleExtend#ADAPTER", tag = 603)
    public final InfunChatBubbleExtend infun_chat_bubble_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunHeadIconExtend#ADAPTER", tag = 601)
    public final InfunHeadIconExtend infun_head_icon_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunInShowExtend#ADAPTER", tag = 602)
    public final InfunInShowExtend infun_in_show_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunMicWaveExtend#ADAPTER", tag = 606)
    public final InfunMicWaveExtend infun_mic_wave_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunRoomBgPicExtend#ADAPTER", tag = 604)
    public final InfunRoomBgPicExtend infun_room_bg_pic_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityLabelExtend#ADAPTER", tag = 5)
    public final CommodityLabelExtend label_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.LevelQuickenCard2DExtend#ADAPTER", tag = 529)
    public final LevelQuickenCard2DExtend level_quicken_card_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.LiveCoverLabel2DExtend#ADAPTER", tag = 537)
    public final LiveCoverLabel2DExtend live_cover_label_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.LudoGamePropExtend#ADAPTER", tag = 401)
    public final LudoGamePropExtend ludo_game_prop_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MakeUpExtend#ADAPTER", tag = 6)
    public final MakeUpExtend makeup_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MallCouponExtend#ADAPTER", tag = 11)
    public final MallCouponExtend mall_coupon_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Mask2DExtend#ADAPTER", tag = 513)
    public final Mask2DExtend mask_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Medal2DExtend#ADAPTER", tag = 502)
    public final Medal2DExtend medal_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MotionExtend#ADAPTER", tag = 10)
    public final MotionExtend motion_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MountExtend#ADAPTER", tag = 8)
    public final MountExtend mount_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.PaletteExtend#ADAPTER", tag = 7)
    public final PaletteExtend palette_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.PersonalDecorateExtend#ADAPTER", tag = 2)
    public final PersonalDecorateExtend personal_decorate_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Prop3DExtend#ADAPTER", tag = 1)
    public final Prop3DExtend prop3d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DExtend#ADAPTER", tag = 509)
    public final RoomBgPic2DExtend room_bg_pic_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomCoverFrame2DExtend#ADAPTER", tag = 539)
    public final RoomCoverFrame2DExtend room_cover_frame_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomSeatExtend#ADAPTER", tag = 13)
    public final RoomSeatExtend room_seat_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.SceneDecorateExtend#ADAPTER", tag = 3)
    public final SceneDecorateExtend scene_decorate_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.SceneExtend#ADAPTER", tag = 9)
    public final SceneExtend scene_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Shout2DExtend#ADAPTER", tag = 526)
    public final Shout2DExtend shout_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DExtend#ADAPTER", tag = 538)
    public final ThemeRoomCard2DExtend theme_room_card_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.UserCardBg2DExtend#ADAPTER", tag = 525)
    public final UserCardBg2DExtend user_card_bg_2d_extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Wheat2DExtend#ADAPTER", tag = 536)
    public final Wheat2DExtend wheat_2d_extend;

    public static final class Builder extends Message.Builder<CommodityExtend, Builder> {
        public BigEmoji2DExtend big_emoji_2d_extend;
        public ChatBubble2DExtend chat_bubble_2d_extend;
        public Coupon2DExtend coupon_2D_extend;
        public CustomFaceExtend custom_face_extend;
        public GeneralPropExtend general_prop_extend;
        public Gift2DExtend gift_2d_extend;
        public GiftEffect2DExtend gift_effect_2d_extend;
        public InfunGiftExtend gift_infun_extend;
        public Hat2DExtend hat_2d_extend;
        public HeadIcon2DExtend head_icon_2d_extend;
        public InShow2DExtend in_show_2d_extend;
        public InfunBigEmoji2DExtend infun_big_emoji_extend;
        public InfunChatBubbleExtend infun_chat_bubble_extend;
        public InfunHeadIconExtend infun_head_icon_extend;
        public InfunInShowExtend infun_in_show_extend;
        public InfunMicWaveExtend infun_mic_wave_extend;
        public InfunRoomBgPicExtend infun_room_bg_pic_extend;
        public CommodityLabelExtend label_extend;
        public LevelQuickenCard2DExtend level_quicken_card_2d_extend;
        public LiveCoverLabel2DExtend live_cover_label_2d_extend;
        public LudoGamePropExtend ludo_game_prop_extend;
        public MakeUpExtend makeup_extend;
        public MallCouponExtend mall_coupon_extend;
        public Mask2DExtend mask_2d_extend;
        public Medal2DExtend medal_2d_extend;
        public MotionExtend motion_extend;
        public MountExtend mount_extend;
        public PaletteExtend palette_extend;
        public PersonalDecorateExtend personal_decorate_extend;
        public Prop3DExtend prop3d_extend;
        public RoomBgPic2DExtend room_bg_pic_2d_extend;
        public RoomCoverFrame2DExtend room_cover_frame_2d_extend;
        public RoomSeatExtend room_seat_extend;
        public SceneDecorateExtend scene_decorate_extend;
        public SceneExtend scene_extend;
        public Shout2DExtend shout_2d_extend;
        public ThemeRoomCard2DExtend theme_room_card_2d_extend;
        public UserCardBg2DExtend user_card_bg_2d_extend;
        public Wheat2DExtend wheat_2d_extend;

        public Builder() {
        }

        public Builder big_emoji_2d_extend(BigEmoji2DExtend r1) {
            this.big_emoji_2d_extend = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityExtend build() {
            return new CommodityExtend(this, super.buildUnknownFields());
        }

        public Builder chat_bubble_2d_extend(ChatBubble2DExtend r1) {
            this.chat_bubble_2d_extend = r1;
            return this;
        }

        public Builder coupon_2D_extend(Coupon2DExtend r1) {
            this.coupon_2D_extend = r1;
            return this;
        }

        public Builder custom_face_extend(CustomFaceExtend r1) {
            this.custom_face_extend = r1;
            return this;
        }

        public Builder general_prop_extend(GeneralPropExtend r1) {
            this.general_prop_extend = r1;
            return this;
        }

        public Builder gift_2d_extend(Gift2DExtend r1) {
            this.gift_2d_extend = r1;
            return this;
        }

        public Builder gift_effect_2d_extend(GiftEffect2DExtend r1) {
            this.gift_effect_2d_extend = r1;
            return this;
        }

        public Builder gift_infun_extend(InfunGiftExtend r1) {
            this.gift_infun_extend = r1;
            return this;
        }

        public Builder hat_2d_extend(Hat2DExtend r1) {
            this.hat_2d_extend = r1;
            return this;
        }

        public Builder head_icon_2d_extend(HeadIcon2DExtend r1) {
            this.head_icon_2d_extend = r1;
            return this;
        }

        public Builder in_show_2d_extend(InShow2DExtend r1) {
            this.in_show_2d_extend = r1;
            return this;
        }

        public Builder infun_big_emoji_extend(InfunBigEmoji2DExtend r1) {
            this.infun_big_emoji_extend = r1;
            return this;
        }

        public Builder infun_chat_bubble_extend(InfunChatBubbleExtend r1) {
            this.infun_chat_bubble_extend = r1;
            return this;
        }

        public Builder infun_head_icon_extend(InfunHeadIconExtend r1) {
            this.infun_head_icon_extend = r1;
            return this;
        }

        public Builder infun_in_show_extend(InfunInShowExtend r1) {
            this.infun_in_show_extend = r1;
            return this;
        }

        public Builder infun_mic_wave_extend(InfunMicWaveExtend r1) {
            this.infun_mic_wave_extend = r1;
            return this;
        }

        public Builder infun_room_bg_pic_extend(InfunRoomBgPicExtend r1) {
            this.infun_room_bg_pic_extend = r1;
            return this;
        }

        public Builder label_extend(CommodityLabelExtend r1) {
            this.label_extend = r1;
            return this;
        }

        public Builder level_quicken_card_2d_extend(LevelQuickenCard2DExtend r1) {
            this.level_quicken_card_2d_extend = r1;
            return this;
        }

        public Builder live_cover_label_2d_extend(LiveCoverLabel2DExtend r1) {
            this.live_cover_label_2d_extend = r1;
            return this;
        }

        public Builder ludo_game_prop_extend(LudoGamePropExtend r1) {
            this.ludo_game_prop_extend = r1;
            return this;
        }

        public Builder makeup_extend(MakeUpExtend r1) {
            this.makeup_extend = r1;
            return this;
        }

        public Builder mall_coupon_extend(MallCouponExtend r1) {
            this.mall_coupon_extend = r1;
            return this;
        }

        public Builder mask_2d_extend(Mask2DExtend r1) {
            this.mask_2d_extend = r1;
            return this;
        }

        public Builder medal_2d_extend(Medal2DExtend r1) {
            this.medal_2d_extend = r1;
            return this;
        }

        public Builder motion_extend(MotionExtend r1) {
            this.motion_extend = r1;
            return this;
        }

        public Builder mount_extend(MountExtend r1) {
            this.mount_extend = r1;
            return this;
        }

        public Builder palette_extend(PaletteExtend r1) {
            this.palette_extend = r1;
            return this;
        }

        public Builder personal_decorate_extend(PersonalDecorateExtend r1) {
            this.personal_decorate_extend = r1;
            return this;
        }

        public Builder prop3d_extend(Prop3DExtend r1) {
            this.prop3d_extend = r1;
            return this;
        }

        public Builder room_bg_pic_2d_extend(RoomBgPic2DExtend r1) {
            this.room_bg_pic_2d_extend = r1;
            return this;
        }

        public Builder room_cover_frame_2d_extend(RoomCoverFrame2DExtend r1) {
            this.room_cover_frame_2d_extend = r1;
            return this;
        }

        public Builder room_seat_extend(RoomSeatExtend r1) {
            this.room_seat_extend = r1;
            return this;
        }

        public Builder scene_decorate_extend(SceneDecorateExtend r1) {
            this.scene_decorate_extend = r1;
            return this;
        }

        public Builder scene_extend(SceneExtend r1) {
            this.scene_extend = r1;
            return this;
        }

        public Builder shout_2d_extend(Shout2DExtend r1) {
            this.shout_2d_extend = r1;
            return this;
        }

        public Builder theme_room_card_2d_extend(ThemeRoomCard2DExtend r1) {
            this.theme_room_card_2d_extend = r1;
            return this;
        }

        public Builder user_card_bg_2d_extend(UserCardBg2DExtend r1) {
            this.user_card_bg_2d_extend = r1;
            return this;
        }

        public Builder wheat_2d_extend(Wheat2DExtend r1) {
            this.wheat_2d_extend = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityExtend> r0 = ProtoAdapter.newMessageAdapter(CommodityExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CommodityExtend(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.prop3d_extend = r2.prop3d_extend;
        this.personal_decorate_extend = r2.personal_decorate_extend;
        this.scene_decorate_extend = r2.scene_decorate_extend;
        this.general_prop_extend = r2.general_prop_extend;
        this.label_extend = r2.label_extend;
        this.makeup_extend = r2.makeup_extend;
        this.palette_extend = r2.palette_extend;
        this.mount_extend = r2.mount_extend;
        this.scene_extend = r2.scene_extend;
        this.motion_extend = r2.motion_extend;
        this.mall_coupon_extend = r2.mall_coupon_extend;
        this.custom_face_extend = r2.custom_face_extend;
        this.room_seat_extend = r2.room_seat_extend;
        this.ludo_game_prop_extend = r2.ludo_game_prop_extend;
        this.head_icon_2d_extend = r2.head_icon_2d_extend;
        this.medal_2d_extend = r2.medal_2d_extend;
        this.in_show_2d_extend = r2.in_show_2d_extend;
        this.gift_2d_extend = r2.gift_2d_extend;
        this.room_bg_pic_2d_extend = r2.room_bg_pic_2d_extend;
        this.big_emoji_2d_extend = r2.big_emoji_2d_extend;
        this.coupon_2D_extend = r2.coupon_2D_extend;
        this.chat_bubble_2d_extend = r2.chat_bubble_2d_extend;
        this.mask_2d_extend = r2.mask_2d_extend;
        this.user_card_bg_2d_extend = r2.user_card_bg_2d_extend;
        this.shout_2d_extend = r2.shout_2d_extend;
        this.level_quicken_card_2d_extend = r2.level_quicken_card_2d_extend;
        this.gift_effect_2d_extend = r2.gift_effect_2d_extend;
        this.hat_2d_extend = r2.hat_2d_extend;
        this.wheat_2d_extend = r2.wheat_2d_extend;
        this.live_cover_label_2d_extend = r2.live_cover_label_2d_extend;
        this.theme_room_card_2d_extend = r2.theme_room_card_2d_extend;
        this.room_cover_frame_2d_extend = r2.room_cover_frame_2d_extend;
        this.infun_head_icon_extend = r2.infun_head_icon_extend;
        this.infun_in_show_extend = r2.infun_in_show_extend;
        this.infun_chat_bubble_extend = r2.infun_chat_bubble_extend;
        this.infun_room_bg_pic_extend = r2.infun_room_bg_pic_extend;
        this.infun_big_emoji_extend = r2.infun_big_emoji_extend;
        this.infun_mic_wave_extend = r2.infun_mic_wave_extend;
        this.gift_infun_extend = r2.gift_infun_extend;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityExtend) == true) goto L8;
        return false;
    L8:
        CommodityExtend r6 = (CommodityExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L89:
        return false;
    L11:
        if (Internal.equals(this.prop3d_extend, r6.prop3d_extend) == false) goto L89;
        if (Internal.equals(this.personal_decorate_extend, r6.personal_decorate_extend) == false) goto L89;
        if (Internal.equals(this.scene_decorate_extend, r6.scene_decorate_extend) == false) goto L89;
        if (Internal.equals(this.general_prop_extend, r6.general_prop_extend) == false) goto L89;
        if (Internal.equals(this.label_extend, r6.label_extend) == false) goto L89;
        if (Internal.equals(this.makeup_extend, r6.makeup_extend) == false) goto L89;
        if (Internal.equals(this.palette_extend, r6.palette_extend) == false) goto L89;
        if (Internal.equals(this.mount_extend, r6.mount_extend) == false) goto L89;
        if (Internal.equals(this.scene_extend, r6.scene_extend) == false) goto L89;
        if (Internal.equals(this.motion_extend, r6.motion_extend) == false) goto L89;
        if (Internal.equals(this.mall_coupon_extend, r6.mall_coupon_extend) == false) goto L89;
        if (Internal.equals(this.custom_face_extend, r6.custom_face_extend) == false) goto L89;
        if (Internal.equals(this.room_seat_extend, r6.room_seat_extend) == false) goto L89;
        if (Internal.equals(this.ludo_game_prop_extend, r6.ludo_game_prop_extend) == false) goto L89;
        if (Internal.equals(this.head_icon_2d_extend, r6.head_icon_2d_extend) == false) goto L89;
        if (Internal.equals(this.medal_2d_extend, r6.medal_2d_extend) == false) goto L89;
        if (Internal.equals(this.in_show_2d_extend, r6.in_show_2d_extend) == false) goto L89;
        if (Internal.equals(this.gift_2d_extend, r6.gift_2d_extend) == false) goto L89;
        if (Internal.equals(this.room_bg_pic_2d_extend, r6.room_bg_pic_2d_extend) == false) goto L89;
        if (Internal.equals(this.big_emoji_2d_extend, r6.big_emoji_2d_extend) == false) goto L89;
        if (Internal.equals(this.coupon_2D_extend, r6.coupon_2D_extend) == false) goto L89;
        if (Internal.equals(this.chat_bubble_2d_extend, r6.chat_bubble_2d_extend) == false) goto L89;
        if (Internal.equals(this.mask_2d_extend, r6.mask_2d_extend) == false) goto L89;
        if (Internal.equals(this.user_card_bg_2d_extend, r6.user_card_bg_2d_extend) == false) goto L89;
        if (Internal.equals(this.shout_2d_extend, r6.shout_2d_extend) == false) goto L89;
        if (Internal.equals(this.level_quicken_card_2d_extend, r6.level_quicken_card_2d_extend) == false) goto L89;
        if (Internal.equals(this.gift_effect_2d_extend, r6.gift_effect_2d_extend) == false) goto L89;
        if (Internal.equals(this.hat_2d_extend, r6.hat_2d_extend) == false) goto L89;
        if (Internal.equals(this.wheat_2d_extend, r6.wheat_2d_extend) == false) goto L89;
        if (Internal.equals(this.live_cover_label_2d_extend, r6.live_cover_label_2d_extend) == false) goto L89;
        if (Internal.equals(this.theme_room_card_2d_extend, r6.theme_room_card_2d_extend) == false) goto L89;
        if (Internal.equals(this.room_cover_frame_2d_extend, r6.room_cover_frame_2d_extend) == false) goto L89;
        if (Internal.equals(this.infun_head_icon_extend, r6.infun_head_icon_extend) == false) goto L89;
        if (Internal.equals(this.infun_in_show_extend, r6.infun_in_show_extend) == false) goto L89;
        if (Internal.equals(this.infun_chat_bubble_extend, r6.infun_chat_bubble_extend) == false) goto L89;
        if (Internal.equals(this.infun_room_bg_pic_extend, r6.infun_room_bg_pic_extend) == false) goto L89;
        if (Internal.equals(this.infun_big_emoji_extend, r6.infun_big_emoji_extend) == false) goto L89;
        if (Internal.equals(this.infun_mic_wave_extend, r6.infun_mic_wave_extend) == false) goto L89;
        if (Internal.equals(this.gift_infun_extend, r6.gift_infun_extend) == false) goto L89;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L161;
        int r1 = unknownFields().hashCode() * 37;
        Prop3DExtend r2 = this.prop3d_extend;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PersonalDecorateExtend r6 = this.personal_decorate_extend;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SceneDecorateExtend r9 = this.scene_decorate_extend;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GeneralPropExtend r12 = this.general_prop_extend;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CommodityLabelExtend r15 = this.label_extend;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        MakeUpExtend r18 = this.makeup_extend;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PaletteExtend r21 = this.palette_extend;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        MountExtend r24 = this.mount_extend;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        SceneExtend r27 = this.scene_extend;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        MotionExtend r30 = this.motion_extend;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        MallCouponExtend r33 = this.mall_coupon_extend;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        CustomFaceExtend r36 = this.custom_face_extend;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        RoomSeatExtend r39 = this.room_seat_extend;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        LudoGamePropExtend r42 = this.ludo_game_prop_extend;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        HeadIcon2DExtend r45 = this.head_icon_2d_extend;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Medal2DExtend r48 = this.medal_2d_extend;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        InShow2DExtend r51 = this.in_show_2d_extend;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Gift2DExtend r54 = this.gift_2d_extend;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        RoomBgPic2DExtend r57 = this.room_bg_pic_2d_extend;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        BigEmoji2DExtend r60 = this.big_emoji_2d_extend;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Coupon2DExtend r63 = this.coupon_2D_extend;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        ChatBubble2DExtend r66 = this.chat_bubble_2d_extend;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Mask2DExtend r69 = this.mask_2d_extend;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        UserCardBg2DExtend r72 = this.user_card_bg_2d_extend;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Shout2DExtend r75 = this.shout_2d_extend;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        LevelQuickenCard2DExtend r78 = this.level_quicken_card_2d_extend;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        GiftEffect2DExtend r81 = this.gift_effect_2d_extend;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Hat2DExtend r84 = this.hat_2d_extend;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Wheat2DExtend r87 = this.wheat_2d_extend;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        LiveCoverLabel2DExtend r90 = this.live_cover_label_2d_extend;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        ThemeRoomCard2DExtend r93 = this.theme_room_card_2d_extend;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        RoomCoverFrame2DExtend r96 = this.room_cover_frame_2d_extend;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        InfunHeadIconExtend r99 = this.infun_head_icon_extend;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        InfunInShowExtend r102 = this.infun_in_show_extend;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        InfunChatBubbleExtend r105 = this.infun_chat_bubble_extend;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        InfunRoomBgPicExtend r108 = this.infun_room_bg_pic_extend;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        InfunBigEmoji2DExtend r111 = this.infun_big_emoji_extend;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        InfunMicWaveExtend r114 = this.infun_mic_wave_extend;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        InfunGiftExtend r117 = this.gift_infun_extend;
        if (r117 == null) goto L159;
        r3 = r117.hashCode();
    L159:
        int r118 = r116 + r3;
        this.hashCode = r118;
        return r118;
    L155:
        r115 = 0;
        goto L156
    L151:
        r112 = 0;
        goto L152
    L147:
        r109 = 0;
        goto L148
    L143:
        r106 = 0;
        goto L144
    L139:
        r103 = 0;
        goto L140
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L161:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.prop3d_extend = this.prop3d_extend;
        r0.personal_decorate_extend = this.personal_decorate_extend;
        r0.scene_decorate_extend = this.scene_decorate_extend;
        r0.general_prop_extend = this.general_prop_extend;
        r0.label_extend = this.label_extend;
        r0.makeup_extend = this.makeup_extend;
        r0.palette_extend = this.palette_extend;
        r0.mount_extend = this.mount_extend;
        r0.scene_extend = this.scene_extend;
        r0.motion_extend = this.motion_extend;
        r0.mall_coupon_extend = this.mall_coupon_extend;
        r0.custom_face_extend = this.custom_face_extend;
        r0.room_seat_extend = this.room_seat_extend;
        r0.ludo_game_prop_extend = this.ludo_game_prop_extend;
        r0.head_icon_2d_extend = this.head_icon_2d_extend;
        r0.medal_2d_extend = this.medal_2d_extend;
        r0.in_show_2d_extend = this.in_show_2d_extend;
        r0.gift_2d_extend = this.gift_2d_extend;
        r0.room_bg_pic_2d_extend = this.room_bg_pic_2d_extend;
        r0.big_emoji_2d_extend = this.big_emoji_2d_extend;
        r0.coupon_2D_extend = this.coupon_2D_extend;
        r0.chat_bubble_2d_extend = this.chat_bubble_2d_extend;
        r0.mask_2d_extend = this.mask_2d_extend;
        r0.user_card_bg_2d_extend = this.user_card_bg_2d_extend;
        r0.shout_2d_extend = this.shout_2d_extend;
        r0.level_quicken_card_2d_extend = this.level_quicken_card_2d_extend;
        r0.gift_effect_2d_extend = this.gift_effect_2d_extend;
        r0.hat_2d_extend = this.hat_2d_extend;
        r0.wheat_2d_extend = this.wheat_2d_extend;
        r0.live_cover_label_2d_extend = this.live_cover_label_2d_extend;
        r0.theme_room_card_2d_extend = this.theme_room_card_2d_extend;
        r0.room_cover_frame_2d_extend = this.room_cover_frame_2d_extend;
        r0.infun_head_icon_extend = this.infun_head_icon_extend;
        r0.infun_in_show_extend = this.infun_in_show_extend;
        r0.infun_chat_bubble_extend = this.infun_chat_bubble_extend;
        r0.infun_room_bg_pic_extend = this.infun_room_bg_pic_extend;
        r0.infun_big_emoji_extend = this.infun_big_emoji_extend;
        r0.infun_mic_wave_extend = this.infun_mic_wave_extend;
        r0.gift_infun_extend = this.gift_infun_extend;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
