SELECT * FROM wallet.promo_card;

SELECT  mp.`name` as `Promo Name`, p.title as Title, p.location as Location, p.offer as Offer,
	mct.`name` as `Type`, mc.`name` as Category, mci.`name` as `Bank Name`,
    mcn.`name` as Network
 from wallet.promo_card as pc 
	inner join promo p on pc.promo_id=p.id
    inner join metadata_card_type mct on pc.card_type_id=mct.id
    inner join metadata_category mc on p.category_id=mc.id
    inner join metadata_card_issuer mci on mct.card_issuer_id=mci.id
    inner join metadata_card_network mcn on mct.card_network_id=mcn.id
    inner join promo_type pt on p.id=pt.promo_id
    inner join metadata_promo mp on pt.type_id=mp.id;