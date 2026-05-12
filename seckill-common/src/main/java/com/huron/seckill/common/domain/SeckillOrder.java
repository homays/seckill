package com.huron.seckill.common.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 秒杀订单表
 * </p>
 *
 * @author huron
 * @since 2026-05-12
 */
@Getter
@Setter
@TableName("t_seckill_order")
public class SeckillOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 活动ID
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 商品ID
     */
    @TableField("goods_id")
    private Long goodsId;

    /**
     * 订单号
     */
    @TableField("order_no")
    private String orderNo;

    /**
     * 秒杀价格(冗余字段)
     */
    @TableField("seckill_price")
    private BigDecimal seckillPrice;

    /**
     * 商品名称(冗余字段)
     */
    @TableField("goods_name")
    private String goodsName;

    /**
     * 商品图片(冗余字段)
     */
    @TableField("goods_img")
    private String goodsImg;

    /**
     * 订单状态(0:待支付 1:待发货 2:已发货 3:已收货 4:已退款 5:已取消 6:已关闭)
     */
    @TableField("status")
    private Byte status;

    /**
     * 订单过期时间
     */
    @TableField("expire_time")
    private LocalDateTime expireTime;

    /**
     * 是否删除(0:未删除 1:已删除)
     */
    @TableField("is_deleted")
    private Byte isDeleted;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
}
