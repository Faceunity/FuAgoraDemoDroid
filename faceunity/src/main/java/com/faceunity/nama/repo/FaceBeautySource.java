package com.faceunity.nama.repo;

import com.faceunity.core.controller.facebeauty.FaceBeautyParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.enumeration.FUFaceBeautyMultiModePropertyEnum;
import com.faceunity.core.enumeration.FUFaceBeautyPropertyModeEnum;
import com.faceunity.core.model.facebeauty.FaceBeauty;
import com.faceunity.core.model.facebeauty.FaceBeautyBlurTypeEnum;
import com.faceunity.core.model.facebeauty.FaceBeautyFilterEnum;
import com.faceunity.nama.FUConfig;
import com.faceunity.nama.R;
import com.faceunity.nama.entity.FaceBeautyBean;
import com.faceunity.nama.entity.FaceBeautyFilterBean;
import com.faceunity.nama.entity.ModelAttributeData;
import com.faceunity.nama.utils.FuDeviceUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * DESC：美颜数据构造
 * Created on 2021/3/27
 */
public class FaceBeautySource {

    public static String BUNDLE_FACE_BEAUTIFICATION = "graphics" + File.separator + "face_beautification.bundle";


    /**
     * 获取默认推荐美颜模型
     *
     * @return
     */
    public static FaceBeauty getDefaultFaceBeauty() {
        FaceBeauty recommendFaceBeauty = new FaceBeauty(new FUBundleData(BUNDLE_FACE_BEAUTIFICATION));
        if (FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE) {
            recommendFaceBeauty.setFilterName(FaceBeautyFilterEnum.ZIRAN_1);
            recommendFaceBeauty.setFilterIntensity(0.4);
            /*美肤*/
            recommendFaceBeauty.setBlurType(FaceBeautyBlurTypeEnum.FineSkin);
            recommendFaceBeauty.setSharpenIntensity(0.6);
            recommendFaceBeauty.setColorIntensity(0.4);
            recommendFaceBeauty.setRedIntensity(0.3);
            recommendFaceBeauty.setFaceThreeIntensity(0.4);
            recommendFaceBeauty.setEyeBrightIntensity(0.4);
            if (FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_TWO) {
                recommendFaceBeauty.setRemovePouchIntensity(0.8);
                recommendFaceBeauty.setRemoveLawPatternIntensity(0.8);
            } else {
                recommendFaceBeauty.setRemovePouchIntensity(0.4);
                recommendFaceBeauty.setRemoveLawPatternIntensity(0.4);
            }
            /*美型*/
            recommendFaceBeauty.setFaceShapeIntensity(1.0);
            recommendFaceBeauty.setEyeEnlargingIntensity(0.4);
            recommendFaceBeauty.setCheekVIntensity(0.5);
            recommendFaceBeauty.setNoseIntensity(0.5);
            recommendFaceBeauty.setMouthIntensity(0.5);
            recommendFaceBeauty.setSmileIntensity(0.35);
            recommendFaceBeauty.setLowerJawIntensity(0.1);
            recommendFaceBeauty.setBlurIntensity(3.3);
        } else {
            recommendFaceBeauty.setBlurIntensity(3.6);
        }
        return recommendFaceBeauty;
    }

    /**
     * 高端机的时候，开启4个相对吃性能的模式
     * 1.祛黑眼圈 MODE2
     * 2.祛法令纹 MODE2
     * 3.大眼 MODE3
     * 4.嘴型 MODE3
     */
    private static void setFaceBeautyPropertyMode(FaceBeauty faceBeauty) {
        /*
         * 多模式属性
         * 属性名称|支持模式|默认模式|最早支持版本
         * 美白 colorIntensity|MODE1 MODE2|MODE2|MODE2 8.2.0;
         * 祛黑眼圈 removePouchIntensity|MODE1 MODE2|MODE2|MODE2 8.2.0;
         * 祛法令纹 removeLawPatternIntensity|MODE1 MODE1|MODE2|MODE2 8.2.0;
         * 窄脸程度 cheekNarrowIntensity|MODE1 MODE2|MODE2|MODE2 8.0.0;
         * 小脸程度 cheekSmallIntensity|MODE1 MODE2|MODE2|MODE2 8.0.0;
         * 大眼程度 eyeEnlargingIntensity|MODE1 MODE2 MODE3|MODE3|MODE2 8.0.0;MODE3 8.2.0;
         * 额头调整程度 forHeadIntensity|MODE1 MODE2|MODE2|MODE2 8.0.0;
         * 瘦鼻程度 noseIntensity|MODE1 MODE2|MODE2|MODE2 8.0.0;
         * 嘴巴调整程度 mouthIntensity|MODE1 MODE2 MODE3|MODE3|MODE2 8.0.0;MODE3 8.2.0;
         */
        faceBeauty.addPropertyMode(FUFaceBeautyMultiModePropertyEnum.REMOVE_POUCH_INTENSITY, FUFaceBeautyPropertyModeEnum.MODE2);
        faceBeauty.addPropertyMode(FUFaceBeautyMultiModePropertyEnum.REMOVE_NASOLABIAL_FOLDS_INTENSITY, FUFaceBeautyPropertyModeEnum.MODE2);
        faceBeauty.addPropertyMode(FUFaceBeautyMultiModePropertyEnum.EYE_ENLARGING_INTENSITY, FUFaceBeautyPropertyModeEnum.MODE3);
        faceBeauty.addPropertyMode(FUFaceBeautyMultiModePropertyEnum.MOUTH_INTENSITY, FUFaceBeautyPropertyModeEnum.MODE3);
    }


    /**
     * 初始化美肤参数
     *
     * @return ArrayList<FaceBeautyBean>
     */
    public static ArrayList<FaceBeautyBean> buildSkinParams() {
        ArrayList<FaceBeautyBean> params = new ArrayList<>();
        //磨皮
        params.add(new FaceBeautyBean(
                        FaceBeautyParam.BLUR_INTENSITY, R.string.beauty_box_heavy_blur_fine,
                        R.drawable.icon_beauty_skin_buffing_close_selector, R.drawable.icon_beauty_skin_buffing_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );
        // 全身磨皮
        params.add(new FaceBeautyBean(
                        FaceBeautyParam.BODY_BLUR_INTENSITY, R.string.beauty_box_heavy_blur_fine_body,
                        R.drawable.icon_beauty_body_blur_close_selector, R.drawable.icon_beauty_body_blur_open_selector
                        , FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_FOUR && !FuDeviceUtils.judgeFunctionInBlackList(FaceBeautyParam.BODY_BLUR_INTENSITY)
                )
        );
        //祛斑痘
        params.add(new FaceBeautyBean(
                        FaceBeautyParam.DELSPOT, R.string.beauty_box_delspot,
                        R.drawable.icon_beauty_skin_delspot_close_selector, R.drawable.icon_beauty_skin_delspot_open_selector, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_THREE && !FuDeviceUtils.judgeFunctionInBlackList(FaceBeautyParam.DELSPOT)
                )
        );
        // 面部丰盈
        params.add(new FaceBeautyBean(
                        FaceBeautyParam.FACIAL_PLUMPING, R.string.beauty_box_facial_plumping,
                        R.drawable.icon_beauty_skin_plumping_close_selector, R.drawable.icon_beauty_skin_plumping_open_selector, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_THREE && !FuDeviceUtils.judgeFunctionInBlackList(FaceBeautyParam.FACIAL_PLUMPING)
                )
        );
        //美白
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.COLOR_INTENSITY, R.string.beauty_box_color_level,
                        R.drawable.icon_beauty_skin_color_close_selector, R.drawable.icon_beauty_skin_color_open_selector, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE,
                        FaceBeautyParam.ENABLE_SKIN_SEG, true, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_FOUR,
                        R.string.beauty_skin_seg_type_overall, R.string.beauty_skin_seg_type_skin, R.string.beauty_skin_seg_type_tips
                )
        );
        //红润
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.RED_INTENSITY, R.string.beauty_box_red_level,
                        R.drawable.icon_beauty_skin_red_close_selector, R.drawable.icon_beauty_skin_red_open_selector, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );
        //清晰
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CLARITY, R.string.beauty_box_clarity,
                        R.drawable.icon_beauty_skin_clarity_close_selector, R.drawable.icon_beauty_skin_clarity_open_selector, FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE)
        );
        //锐化
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.SHARPEN_INTENSITY, R.string.beauty_box_sharpen,
                        R.drawable.icon_beauty_skin_sharpen_close_selector, R.drawable.icon_beauty_skin_sharpen_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );
        //五官立体
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.FACE_THREED, R.string.beauty_face_three,
                        R.drawable.icon_beauty_skin_face_three_close_selector, R.drawable.icon_beauty_skin_face_three_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE)
        );
        //亮眼
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_BRIGHT_INTENSITY, R.string.beauty_box_eye_bright,
                        R.drawable.icon_beauty_skin_eyes_bright_close_selector, R.drawable.icon_beauty_skin_eyes_bright_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );
        //美牙
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.TOOTH_WHITEN_INTENSITY, R.string.beauty_box_tooth_whiten,
                        R.drawable.icon_beauty_skin_teeth_close_selector, R.drawable.icon_beauty_skin_teeth_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );
        //去黑眼圈
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.REMOVE_POUCH_INTENSITY, R.string.beauty_micro_pouch,
                        R.drawable.icon_beauty_skin_dark_circles_close_selector, R.drawable.icon_beauty_skin_dark_circles_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE)
        );
        //去法令纹
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, R.string.beauty_micro_nasolabial,
                        R.drawable.icon_beauty_skin_wrinkle_close_selector, R.drawable.icon_beauty_skin_wrinkle_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE)
        );

        return params;
    }

    /**
     * 初始化美型参数
     *
     * @return ArrayList<FaceBeautyBean>
     */
    public static ArrayList<FaceBeautyBean> buildShapeParams() {
        ArrayList<FaceBeautyBean> params = new ArrayList<>();
//        params.add(
//                new FaceBeautyBean(
//                        "", R.string.avatar_face_face,
//                        R.drawable.icon_beauty_shape_face_shape_close_selector, R.drawable.icon_beauty_shape_face_shape_open_selector, FaceBeautyBean.ButtonType.SUB_ITEM_BUTTON
//                )
//        );
        params.add(
                new FaceBeautyBean(
                        "key_sub", R.string.beauty_box_cheek_thinning,
                        R.drawable.icon_beauty_shape_face_cheekthin_close_selector,
                        R.drawable.icon_beauty_shape_face_cheekthin_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE,
                        FaceBeautyBean.ButtonType.SUB_ITEM_BUTTON
                )
        );

//        //瘦脸
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_THINNING_INTENSITY, R.string.beauty_box_cheek_thinning,
//                        R.drawable.icon_beauty_shape_face_cheekthin_close_selector, R.drawable.icon_beauty_shape_face_cheekthin_open_selector
//                )
//        );
//
//        //长脸
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_LONG_INTENSITY, R.string.beauty_box_cheek_long_face,
//                        R.drawable.icon_beauty_shape_face_long_close_selector, R.drawable.icon_beauty_shape_face_long_open_selector
//                )
//        );
//
//        //圆脸
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, R.string.beauty_box_cheek_round_face,
//                        R.drawable.icon_beauty_shape_face_round_close_selector, R.drawable.icon_beauty_shape_face_round_open_selector
//                )
//        );
//
//        // 鹅蛋脸
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_FACE_OVAL_INTENSITY, R.string.beauty_box_cheek_round_face_oval,
//                        R.drawable.icon_beauty_shape_face_oval_selector, R.drawable.icon_beauty_shape_face_oval_open_selector
//                )
//        );

        //V脸
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_V_INTENSITY, R.string.beauty_box_cheek_v,
                        R.drawable.icon_beauty_shape_face_v_close_selector, R.drawable.icon_beauty_shape_face_v_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

//        // 眼尾提升
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_V_EYE_TAIL_INTENSITY, R.string.beauty_box_cheek_v_eye_tail,
//                        R.drawable.icon_beauty_shape_eye_tail_close_selector, R.drawable.icon_beauty_shape_eye_tail_open_selector,
//                        DemoConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
//                )
//        );

//        // V下巴
//        params.add(
//                new FaceBeautyBean(
//                        FaceBeautyParam.CHEEK_V_CHIN_INTENSITY, R.string.beauty_box_cheek_v_chin,
//                        R.drawable.icon_beauty_shape_face_v_chin_selector, R.drawable.icon_beauty_shape_face_v_chin_open_selector,
//                        DemoConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
//                )
//        );

        //窄脸
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_NARROW_INTENSITY, R.string.beauty_box_cheek_narrow,
                        R.drawable.icon_beauty_shape_face_narrow_close_selector, R.drawable.icon_beauty_shape_face_narrow_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //小脸 -> 短脸  --使用的参数是以前小脸的
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_SHORT_INTENSITY, R.string.beauty_box_cheek_short,
                        R.drawable.icon_beauty_shape_face_short_close_selector, R.drawable.icon_beauty_shape_face_short_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //小脸 -> 新增
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_SMALL_INTENSITY, R.string.beauty_box_cheek_small,
                        R.drawable.icon_beauty_shape_face_little_close_selector, R.drawable.icon_beauty_shape_face_little_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 小头
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_SMALL_HEAD_INTENSITY, R.string.beauty_box_small_head,
                        R.drawable.icon_beauty_shape_small_head_close_selector, R.drawable.icon_beauty_shape_small_head_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 提拉
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_FACE_LIFT_INTENSITY, R.string.beauty_box_face_lift,
                        R.drawable.icon_beauty_shape_face_lift_close_selector, R.drawable.icon_beauty_shape_face_lift_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //瘦颧骨
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_CHEEKBONES_INTENSITY, R.string.beauty_box_cheekbones,
                        R.drawable.icon_beauty_shape_cheek_bones_close_selector, R.drawable.icon_beauty_shape_cheek_bones_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //瘦下颌骨
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_LOW_JAW_INTENSITY, R.string.beauty_box_lower_jaw,
                        R.drawable.icon_beauty_shape_lower_jaw_close_selector, R.drawable.icon_beauty_shape_lower_jaw_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //大眼
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_ENLARGING_INTENSITY, R.string.beauty_box_eye_enlarge,
                        R.drawable.icon_beauty_shape_enlarge_eye_close_selector, R.drawable.icon_beauty_shape_enlarge_eye_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //圆眼
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_CIRCLE_INTENSITY, R.string.beauty_box_eye_circle,
                        R.drawable.icon_beauty_shape_round_eye_close_selector, R.drawable.icon_beauty_shape_round_eye_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //瞳孔大小
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_PUPIL_INTENSITY, R.string.beauty_box_intensity_eye_pupil,
                        R.drawable.icon_beauty_shape_pupil_close_selector, R.drawable.icon_beauty_shape_pupil_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //下巴
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHIN_INTENSITY, R.string.beauty_box_intensity_chin,
                        R.drawable.icon_beauty_shape_chin_close_selector, R.drawable.icon_beauty_shape_chin_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //额头
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.FOREHEAD_INTENSITY, R.string.beauty_box_intensity_forehead,
                        R.drawable.icon_beauty_shape_forehead_close_selector, R.drawable.icon_beauty_shape_forehead_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //瘦鼻
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.NOSE_INTENSITY, R.string.beauty_box_intensity_nose,
                        R.drawable.icon_beauty_shape_thin_nose_close_selector, R.drawable.icon_beauty_shape_thin_nose_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 鼻梁
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_NOSE_BRIDGE_INTENSITY, R.string.beauty_box_intensity_nose_bridge,
                        R.drawable.icon_beauty_shape_nose_bridge_selector, R.drawable.icon_beauty_nose_bridge_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 鼻尖
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_NOSE_INTENSITY, R.string.beauty_box_intensity_nose_tips,
                        R.drawable.icon_beauty_shape_nose_tips_selector, R.drawable.icon_beauty_nose_tips_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 鼻翼
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.NOSE_ALAR_INTENSITY, R.string.beauty_box_intensity_nose_alar,
                        R.drawable.icon_beauty_shape_nose_alar_close_selector, R.drawable.icon_beauty_shape_nose_alar_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //嘴型
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.MOUTH_INTENSITY, R.string.beauty_box_intensity_mouth,
                        R.drawable.icon_beauty_shape_mouth_close_selector, R.drawable.icon_beauty_shape_mouth_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //嘴唇厚度
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_LIP_THICK, R.string.beauty_lip_thick,
                        R.drawable.icon_beauty_shape_lip_thick_close_selector, R.drawable.icon_beauty_shape_lip_thick_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE)
        );

        // 嘴宽
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.MOUTH_WIDTH_INTENSITY, R.string.beauty_box_intensity_mouth_width,
                        R.drawable.icon_beauty_shape_mouth_width_close_selector, R.drawable.icon_beauty_shape_mouth_width_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 嘟嘟唇
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CHEEK_LIP_POUT, R.string.beauty_box_cheek_lip_pout,
                        R.drawable.icon_beauty_shape_lip_pout_close_selector, R.drawable.icon_beauty_shape_lip_pout_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_THREE
                )
        );

        //眼睛位置
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_EYE_HEIGHT, R.string.beauty_eye_height,
                        R.drawable.icon_beauty_shape_eye_height_close_selector, R.drawable.icon_beauty_shape_eye_height_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE)
        );

        //开眼角
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.CANTHUS_INTENSITY, R.string.beauty_micro_canthus,
                        R.drawable.icon_beauty_shape_open_eyes_close_selector, R.drawable.icon_beauty_shape_open_eyes_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        // 外眼角
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_OUTTER_INTENSITY, R.string.beauty_box_intensity_eye_outter,
                        R.drawable.icon_beauty_shape_eye_outter_close_selector, R.drawable.icon_beauty_shape_eye_outter_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //眼睑下至
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_EYE_LID, R.string.beauty_eye_lid,
                        R.drawable.icon_beauty_shape_eye_lid_close_selector, R.drawable.icon_beauty_shape_eye_lid_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE)
        );

        //眼距
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_SPACE_INTENSITY, R.string.beauty_micro_eye_space,
                        R.drawable.icon_beauty_shape_distance_close_selector, R.drawable.icon_beauty_shape_distance_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //眼睛角度
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.EYE_ROTATE_INTENSITY, R.string.beauty_micro_eye_rotate,
                        R.drawable.icon_beauty_shape_angle_close_selector, R.drawable.icon_beauty_shape_angle_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //长鼻
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.LONG_NOSE_INTENSITY, R.string.beauty_micro_long_nose,
                        R.drawable.icon_beauty_shape_proboscis_close_selector, R.drawable.icon_beauty_shape_proboscis_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //缩人中
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.PHILTRUM_INTENSITY, R.string.beauty_micro_philtrum,
                        R.drawable.icon_beauty_shape_shrinking_close_selector, R.drawable.icon_beauty_shape_shrinking_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //微笑嘴角
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.SMILE_INTENSITY, R.string.beauty_micro_smile,
                        R.drawable.icon_beauty_shape_smile_close_selector, R.drawable.icon_beauty_shape_smile_open_selector,
                        FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //眉毛上下
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.BROW_HEIGHT_INTENSITY, R.string.beauty_brow_height,
                        R.drawable.icon_beauty_shape_brow_height_close_selector, R.drawable.icon_beauty_shape_brow_height_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //眉间距
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.BROW_SPACE_INTENSITY, R.string.beauty_brow_space,
                        R.drawable.icon_beauty_shape_brow_space_close_selector, R.drawable.icon_beauty_shape_brow_space_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE
                )
        );

        //眉毛粗细
        params.add(
                new FaceBeautyBean(
                        FaceBeautyParam.INTENSITY_BROW_THICK, R.string.beauty_brow_thick,
                        R.drawable.icon_beauty_shape_brow_thick_close_selector, R.drawable.icon_beauty_shape_brow_thick_open_selector,
                        FUConfig.DEVICE_LEVEL > FuDeviceUtils.DEVICE_LEVEL_ONE)
        );
        return params;
    }

    /**
     * 加载脸型子项
     *
     * @return ArrayList<FaceBeautyBean>
     */
    public static ArrayList<FaceBeautyBean> buildFaceShapeSubItemParams() {
        return buildSubItemParams(FaceBeautyParam.FACE_SHAPE);
    }

    public static ArrayList<FaceBeautyBean> buildSubItemParams(String key) {
        ArrayList<FaceBeautyBean> params = new ArrayList<>();
        if (key != null && !key.isEmpty()) {
            if (key.equals(FaceBeautyParam.FACE_SHAPE)) {
                //返回
                params.add(
                        new FaceBeautyBean(
                                "sub_back", R.string.back,
                                R.mipmap.icon_beauty_back,
                                R.mipmap.icon_beauty_back,
                                FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_ONE,
                                FaceBeautyBean.ButtonType.BACK_BUTTON
                        )
                );

                // 自然 -> 分子集之前的瘦脸
                params.add(
                        new FaceBeautyBean(
                                FaceBeautyParam.CHEEK_THINNING_INTENSITY, R.string.beauty_box_cheek_natural,
                                R.drawable.icon_beauty_shape_face_natural_close_selector, R.drawable.icon_beauty_shape_face_natural_open_selector
                        )
                );

                // 长脸
                params.add(
                        new FaceBeautyBean(
                                FaceBeautyParam.CHEEK_LONG_INTENSITY, R.string.beauty_box_cheek_long_face,
                                R.drawable.icon_beauty_shape_face_long_close_selector, R.drawable.icon_beauty_shape_face_long_open_selector
                        )
                );

                // 圆脸
                params.add(
                        new FaceBeautyBean(
                                FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, R.string.beauty_box_cheek_round_face,
                                R.drawable.icon_beauty_shape_face_round_close_selector, R.drawable.icon_beauty_shape_face_round_open_selector
                        )
                );

                // 鹅蛋脸
                params.add(
                        new FaceBeautyBean(
                                FaceBeautyParam.CHEEK_FACE_OVAL_INTENSITY, R.string.beauty_box_cheek_round_face_oval,
                                R.drawable.icon_beauty_shape_face_oval_selector, R.drawable.icon_beauty_shape_face_oval_open_selector
                        )
                );
            }
        }

        return params;
    }

    /**
     * 初始化参数扩展列表
     *
     * @return HashMap<String, ModelAttributeData>
     */
    /**
     * 初始化参数扩展列表
     *
     * @return HashMap<String, ModelAttributeData>
     */
    public static HashMap<String, ModelAttributeData> buildModelAttributeRange() {
        if (FUConfig.DEVICE_LEVEL >= FuDeviceUtils.DEVICE_LEVEL_TWO) {
            return buildModelAttributeRangeHighDevice();
        } else if (FUConfig.DEVICE_LEVEL == FuDeviceUtils.DEVICE_LEVEL_ONE) {
            return buildModelAttributeRangeLowDevice();
        } else {
            return buildModelAttributeRangeMinusOneDevice();
        }
    }

    /**
     * 高端机
     *
     * @return
     */
    public static HashMap<String, ModelAttributeData> buildModelAttributeRangeHighDevice() {
        HashMap<String, ModelAttributeData> params = new HashMap<>();
        /*美肤*/
        params.put(FaceBeautyParam.COLOR_INTENSITY, new ModelAttributeData(0.4, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.ENABLE_SKIN_SEG, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.BLUR_INTENSITY, new ModelAttributeData(3.3, 0.0, 0.0, 6.0));
        params.put(FaceBeautyParam.BODY_BLUR_INTENSITY, new ModelAttributeData(3.3, 0.0, 0.0, 6.0));
        params.put(FaceBeautyParam.RED_INTENSITY, new ModelAttributeData(0.3, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.SHARPEN_INTENSITY, new ModelAttributeData(0.6, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_BRIGHT_INTENSITY, new ModelAttributeData(0.3, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.TOOTH_WHITEN_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.REMOVE_POUCH_INTENSITY, new ModelAttributeData(0.8, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, new ModelAttributeData(0.8, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.FACE_THREED, new ModelAttributeData(0.4, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CLARITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.DELSPOT, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.FACIAL_PLUMPING, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        /*美型*/
        params.put(FaceBeautyParam.FACE_SHAPE_INTENSITY, new ModelAttributeData(1.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_THINNING_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put("sub_back", new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put("key_sub", new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_LIP_POUT, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_LONG_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_FACE_OVAL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_INTENSITY, new ModelAttributeData(0.5, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_EYE_TAIL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_CHIN_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NARROW_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_SHORT_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_SMALL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_CHEEKBONES_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_LOW_JAW_INTENSITY, new ModelAttributeData(0.1, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_FACE_LIFT_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_SMALL_HEAD_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_ENLARGING_INTENSITY, new ModelAttributeData(0.4, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_CIRCLE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHIN_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_PUPIL_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NOSE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NOSE_BRIDGE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_OUTTER_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.MOUTH_WIDTH_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.NOSE_ALAR_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.FOREHEAD_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.NOSE_INTENSITY, new ModelAttributeData(0.5, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.MOUTH_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CANTHUS_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_SPACE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_ROTATE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.LONG_NOSE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.PHILTRUM_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.SMILE_INTENSITY, new ModelAttributeData(0.35, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.BROW_HEIGHT_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.BROW_SPACE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_EYE_LID, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_EYE_HEIGHT, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_BROW_THICK, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_LIP_THICK, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        return params;
    }

    /**
     * 低端机
     *
     * @return
     */
    public static HashMap<String, ModelAttributeData> buildModelAttributeRangeLowDevice() {
        HashMap<String, ModelAttributeData> params = buildModelAttributeRangeHighDevice();
        /*修改项*/
        params.put(FaceBeautyParam.REMOVE_POUCH_INTENSITY, new ModelAttributeData(0.4, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, new ModelAttributeData(0.4, 0.0, 0.0, 1.0));
        return params;
    }

    /**
     * -1机型
     *
     * @return
     */
    public static HashMap<String, ModelAttributeData> buildModelAttributeRangeMinusOneDevice() {
        HashMap<String, ModelAttributeData> params = new HashMap<>();
        /*美肤*/
        params.put(FaceBeautyParam.COLOR_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.ENABLE_SKIN_SEG, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.BLUR_INTENSITY, new ModelAttributeData(3.6, 0.0, 0.0, 6.0));
        params.put(FaceBeautyParam.BODY_BLUR_INTENSITY, new ModelAttributeData(3.6, 0.0, 0.0, 6.0));
        params.put(FaceBeautyParam.RED_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.SHARPEN_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_BRIGHT_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.TOOTH_WHITEN_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.REMOVE_POUCH_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.REMOVE_NASOLABIAL_FOLDS_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.FACE_THREED, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CLARITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.DELSPOT, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        /*美型*/
        params.put(FaceBeautyParam.FACE_SHAPE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_THINNING_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put("sub_back", new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put("key_sub", new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_LIP_POUT, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_LONG_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_CIRCLE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_FACE_OVAL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_EYE_TAIL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_V_CHIN_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NARROW_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_SHORT_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_SMALL_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_CHEEKBONES_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_LOW_JAW_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_FACE_LIFT_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_SMALL_HEAD_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_ENLARGING_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_CIRCLE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.CHIN_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_PUPIL_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NOSE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CHEEK_NOSE_BRIDGE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_OUTTER_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.MOUTH_WIDTH_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.NOSE_ALAR_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.FOREHEAD_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.NOSE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.MOUTH_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.CANTHUS_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_SPACE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.EYE_ROTATE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.LONG_NOSE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.PHILTRUM_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.SMILE_INTENSITY, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.BROW_HEIGHT_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.BROW_SPACE_INTENSITY, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_EYE_LID, new ModelAttributeData(0.0, 0.0, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_EYE_HEIGHT, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_BROW_THICK, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        params.put(FaceBeautyParam.INTENSITY_LIP_THICK, new ModelAttributeData(0.5, 0.5, 0.0, 1.0));
        return params;
    }


    /**
     * 初始化滤镜参数
     *
     * @return ArrayList<FaceBeautyFilterBean>
     */
    public static ArrayList<FaceBeautyFilterBean> buildFilters() {
        ArrayList<FaceBeautyFilterBean> filters = new ArrayList<>();
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.ORIGIN, R.mipmap.icon_beauty_filter_cancel, R.string.origin, 0.0));
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.ZIRAN_1, R.mipmap.icon_beauty_filter_natural_1, R.string.ziran_1));
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.ZHIGANHUI_1, R.mipmap.icon_beauty_filter_texture_gray_1, R.string.zhiganhui_1));
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.BAILIANG_1, R.mipmap.icon_beauty_filter_bailiang_1, R.string.bailiang_1));
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.FENNEN_1, R.mipmap.icon_beauty_filter_fennen_1, R.string.fennen_1));
        filters.add(new FaceBeautyFilterBean(FaceBeautyFilterEnum.LENGSEDIAO_1, R.mipmap.icon_beauty_filter_lengsediao_1, R.string.lengsediao_1));
        return filters;
    }

}
