import service from '../service.js';

export function getSchoolList(data) {
    return service({
        url: `/school/school/list`,
        method: 'get',
        params: data
    })
}

export function getSchoolDetail(schoolId) {
    return service({
        url: `/school/school/` + schoolId,
        method: 'get',
    })
}

export function getMajorList(data) {
    return service({
        url: `major/major/list`,
        method: 'get',
        params: data
    })
}

export function getMajorDetail(schoolId) {
    return service({
        url: `/major/major/` + schoolId,
        method: 'get',
    })
}

// 层级联动接口
export function getCategorySelect(data) {
    return service({
        url: '/major/major/listCategory/' + data.argement,
        method: 'get',
    })
}

export function getTypeeSelect(data) {
    return service({
        url: '/major/major/listTypee/' + data.category,
        method: 'get',
    })
}

export function getExpertList(data) {
    return service({
        url: '/expert/expert/list',
        method: 'get',
        params: data
    })
}

export function getRecommod(data) {
    return service({
        url: '/recommend/recommend/list',
        method: "get",
        params: data,
    });
}

export function getVolunteer(data) {
    return service({
        url: '/volunteer/volunteer/list',
        method: 'get',
        params: data,
    })
}

